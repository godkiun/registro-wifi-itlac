import sys
import os
import platform
import socket
import json
import subprocess
import urllib.request
import urllib.parse
import re
import tkinter as tk
from tkinter import ttk, messagebox

# ITLAC WiFi Registration Endpoint
SERVER_URL = "http://201.147.239.19/sii_ext/acceso_iv/wifi/xinf.php"
USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64)"

def sanitize_input(text: str) -> str:
    # Port of remove1 from original ITLAC code
    original = "áàäéèëíìïóòöúùuñÁÀÄÉÈËÍÌÏÓÒÖÚÙÜÑçÇ'=<>"
    ascii_eq = "aaaeeeiiiooouuunAAAEEEIIIOOOUUUNcC0000"
    trans = str.maketrans({original[i]: ascii_eq[i] for i in range(min(len(original), len(ascii_eq)))})
    return text.translate(trans)

def get_network_interfaces():
    adapters = []
    # 1. Try powershell Get-NetAdapter
    try:
        ps_cmd = 'Get-NetAdapter | Select-Object Name, Status, InterfaceDescription, MacAddress | ConvertTo-Json'
        res = subprocess.run(['powershell', '-NoProfile', '-Command', ps_cmd], capture_output=True, text=True, timeout=6)
        if res.returncode == 0 and res.stdout.strip():
            data = json.loads(res.stdout)
            if isinstance(data, dict):
                data = [data]
            for item in data:
                mac = (item.get('MacAddress') or '').strip().upper()
                name = (item.get('Name') or '').strip()
                desc = (item.get('InterfaceDescription') or '').strip()
                status = (item.get('Status') or '').strip()
                if mac and len(mac) >= 12:
                    adapters.append({
                        'name': name,
                        'desc': desc,
                        'status': status,
                        'mac': mac.replace(':', '-')
                    })
    except Exception:
        pass

    # 2. Try getmac as fallback if powershell failed
    if not adapters:
        try:
            res = subprocess.run(['getmac', '/v', '/fo', 'csv'], capture_output=True, text=True, timeout=5)
            lines = res.stdout.strip().splitlines()
            for line in lines[1:]:
                parts = [p.strip(' "\'') for p in line.split(',')]
                if len(parts) >= 3:
                    name, desc, mac = parts[0], parts[1], parts[2].upper()
                    if mac and 'N/A' not in mac and len(mac) >= 12:
                        adapters.append({
                            'name': name,
                            'desc': desc,
                            'status': 'Activo' if 'desconectados' not in line.lower() else 'Desconectado',
                            'mac': mac.replace(':', '-')
                        })
        except Exception:
            pass

    return adapters

def get_best_wifi_adapter(adapters):
    # Prioritize active Wi-Fi adapters
    for a in adapters:
        if a['status'].lower() in ['up', 'activo'] and ('wi-fi' in a['name'].lower() or 'wi-fi' in a['desc'].lower() or 'wireless' in a['desc'].lower() or '802.11' in a['desc'].lower()):
            return a
    # Fallback to any active adapter
    for a in adapters:
        if a['status'].lower() in ['up', 'activo']:
            return a
    # Fallback to first adapter found
    if adapters:
        return adapters[0]
    return {'name': 'Default', 'desc': 'Adaptador', 'status': 'Unknown', 'mac': '00-00-00-00-00-00'}

def get_system_details():
    os_name = platform.system().lower()
    hostname = socket.gethostname()
    try:
        ip = socket.gethostbyname(hostname)
    except Exception:
        ip = "127.0.0.1"
    return os_name, hostname, ip

class ItlacApp(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("ITLAC - Registro WiFi Oficial")
        self.geometry("460x420")
        self.resizable(False, False)
        self.configure(bg="#0F2B48")

        self.os_name, self.hostname, self.ip = get_system_details()
        self.adapters = get_network_interfaces()
        self.selected_adapter = get_best_wifi_adapter(self.adapters)

        # Center window
        self.center_window()
        self.create_widgets()

    def center_window(self):
        self.update_idletasks()
        width = self.winfo_width()
        height = self.winfo_height()
        x = (self.winfo_screenwidth() // 2) - (width // 2)
        y = (self.winfo_screenheight() // 2) - (height // 2)
        self.geometry(f"{width}x{height}+{x}+{y}")

    def create_widgets(self):
        # Header banner
        header_frame = tk.Frame(self, bg="#1B396A", height=65)
        header_frame.pack(fill="x")

        lbl_title = tk.Label(
            header_frame,
            text="INSTITUTO TECNOLÓGICO DE LÁZARO CÁRDENAS",
            font=("Segoe UI", 10, "bold"),
            fg="#FFFFFF",
            bg="#1B396A"
        )
        lbl_title.pack(pady=(12, 2))

        lbl_subtitle = tk.Label(
            header_frame,
            text="Módulo de Registro de Dispositivo WiFi (SII)",
            font=("Segoe UI", 9),
            fg="#A0C4E8",
            bg="#1B396A"
        )
        lbl_subtitle.pack(pady=(0, 8))

        # Main Card
        card = tk.Frame(self, bg="#FFFFFF", padx=25, pady=20, relief="flat")
        card.pack(fill="both", expand=True, padx=20, pady=15)

        # Student ID
        lbl_user = tk.Label(card, text="Número de Control:", font=("Segoe UI", 10, "bold"), fg="#333333", bg="#FFFFFF")
        lbl_user.grid(row=0, column=0, sticky="w", pady=(0, 5))

        self.ent_user = ttk.Entry(card, font=("Segoe UI", 11))
        self.ent_user.grid(row=1, column=0, columnspan=2, sticky="ew", pady=(0, 12))
        self.ent_user.focus()

        # Password
        lbl_pass = tk.Label(card, text="Contraseña del SII:", font=("Segoe UI", 10, "bold"), fg="#333333", bg="#FFFFFF")
        lbl_pass.grid(row=2, column=0, sticky="w", pady=(0, 5))

        self.ent_pass = ttk.Entry(card, font=("Segoe UI", 11), show="•")
        self.ent_pass.grid(row=3, column=0, columnspan=2, sticky="ew", pady=(0, 15))

        # Detected Hardware Details Box
        info_frame = tk.LabelFrame(card, text=" Datos de Conexión Detectados ", font=("Segoe UI", 8, "bold"), fg="#1B396A", bg="#F4F7FB", padx=10, pady=8)
        info_frame.grid(row=4, column=0, columnspan=2, sticky="ew", pady=(0, 15))

        mac_val = self.selected_adapter['mac']
        net_val = self.selected_adapter['name']

        lbl_mac = tk.Label(info_frame, text=f"Dirección MAC Wi-Fi: {mac_val}", font=("Consolas", 9, "bold"), fg="#0B4F6C", bg="#F4F7FB")
        lbl_mac.pack(anchor="w")

        lbl_ip = tk.Label(info_frame, text=f"IP Local: {self.ip}  |  Host: {self.hostname}", font=("Segoe UI", 8), fg="#666666", bg="#F4F7FB")
        lbl_ip.pack(anchor="w", pady=(2, 0))

        # Buttons Frame
        btn_frame = tk.Frame(card, bg="#FFFFFF")
        btn_frame.grid(row=5, column=0, columnspan=2, sticky="ew", pady=(5, 0))

        btn_submit = tk.Button(
            btn_frame,
            text="REGISTRAR EQUIPO",
            font=("Segoe UI", 10, "bold"),
            bg="#1B396A",
            fg="#FFFFFF",
            activebackground="#142C52",
            activeforeground="#FFFFFF",
            relief="flat",
            padx=15,
            pady=8,
            cursor="hand2",
            command=self.process_registration
        )
        btn_submit.pack(side="left", expand=True, fill="x", padx=(0, 5))

        btn_cancel = tk.Button(
            btn_frame,
            text="Salir",
            font=("Segoe UI", 10),
            bg="#E0E0E0",
            fg="#333333",
            relief="flat",
            padx=10,
            pady=8,
            cursor="hand2",
            command=self.destroy
        )
        btn_cancel.pack(side="right", padx=(5, 0))

        card.columnconfigure(0, weight=1)

    def process_registration(self):
        user = sanitize_input(self.ent_user.get().strip())
        password = sanitize_input(self.ent_pass.get().strip())

        if not user or not password:
            messagebox.showwarning("Campos Requeridos", "Por favor ingresa tu Número de Control y Contraseña del SII.")
            return

        mac = self.selected_adapter['mac']
        if not mac or mac == "00-00-00-00-00-00":
            messagebox.showerror("Error", "No se detectó una dirección MAC válida.")
            return

        # Confirmation dialog matching original ITLAC app
        msg = f"Número de control: {user}\nDirección MAC: {mac}\n\n¿Deseas registrar este equipo en la red del ITLAC?"
        if not messagebox.askokcancel("Confirmación de Datos", msg):
            return

        self.send_to_server(user, password, edit="no_editar")

    def send_to_server(self, user, password, edit):
        mac = self.selected_adapter['mac']
        payload = [{
            "usr": user,
            "pss": password,
            "editar": edit,
            "os": self.os_name,
            "host": self.hostname,
            "ip": self.ip,
            "mac": mac,
            "tipo_equipo": "ORDENADOR"
        }]

        json_str = json.dumps(payload)
        url_encoded_json = urllib.parse.quote(json_str)
        post_data = f"json={url_encoded_json}".encode('utf-8')

        try:
            req = urllib.request.Request(
                SERVER_URL,
                data=post_data,
                headers={
                    "User-Agent": USER_AGENT,
                    "Content-Type": "application/x-www-form-urlencoded",
                    "Accept-Language": "es-MX,es;q=0.9,en;q=0.8"
                }
            )
            with urllib.request.urlopen(req, timeout=10) as response:
                resp_text = response.read().decode('utf-8', errors='ignore')

            # Process response matching ITLAC logic
            if "Ya tiene Registrado un equipo" in resp_text:
                update_msg = (
                    "Ya tienes un equipo registrado. Lo puedes cambiar.\n"
                    "Una vez que presiones Aceptar no podrás revertir la información y "
                    "no tendrás acceso a internet hasta previa confirmación del Administrador de Redes.\n"
                    "Podrás verificar si se te ha activado en el SII en el módulo:\n"
                    "INFORMACIÓN ESCOLAR -> Registro Vehicular/Wifi.\n\n"
                    "¿Deseas actualizar los datos con este equipo?"
                )
                if messagebox.askyesno("¿Deseas Actualizar los Datos?", update_msg):
                    self.send_to_server(user, password, edit="si_editar")
                return

            if "Se actualizo" in resp_text:
                messagebox.showinfo(
                    "Actualización Correcta",
                    "¡Actualización correcta!\n\nPodrás verificar el estado de activación en tu cuenta del SII:\n"
                    "Módulo INFORMACIÓN ESCOLAR -> Registro Vehicular/Wifi."
                )
                self.destroy()
                return

            if "Usuario no encontrado" in resp_text:
                messagebox.showerror("Alerta", "Usuario no encontrado.\nVerifica tu número de control y contraseña.")
                return

            if "Alumno registrado l Se registro wifi" in resp_text or "Se registro alumno l Se registro wifi" in resp_text:
                messagebox.showinfo(
                    "Registro Exitoso",
                    "--> Se registró Wi-Fi correctamente.\n\n"
                    "Podrás verificar si se te ha activado en el SII:\n"
                    "Módulo INFORMACIÓN ESCOLAR -> Registro Vehicular/Wifi."
                )
                self.destroy()
                return

            if "Informacion insuficiente" in resp_text:
                messagebox.showwarning("Alerta", "Información insuficiente recibida por el servidor.")
                return

            # Generic response if server sent custom message
            messagebox.showinfo("Respuesta del Servidor", f"Respuesta:\n{resp_text.strip()}")

        except Exception as e:
            messagebox.showerror("Error de Conexión", f"No se pudo conectar al servidor del ITLAC ({SERVER_URL}).\n\nDetalle del error: {e}")

if __name__ == "__main__":
    app = ItlacApp()
    app.mainloop()
