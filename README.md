# Registro WiFi ITLAC (Alternativa en Python para Windows 11)

Herramienta de escritorio ligera en **Python + Tkinter** que reemplaza el antiguo cliente/applet Java oficial del Instituto Tecnológico de Lázaro Cárdenas (ITLAC) para registrar dispositivos en la red WiFi institucional.

## ¿Por qué existe este proyecto?
El programa original (`Itlac_Wifi_Registro.jar`) dependía de una versión antigua de Java que suele fallar o no ejecutarse correctamente en **Windows 11**. Esta versión reimplementa el flujo de registro de forma nativa en Python, detectando automáticamente las interfaces de red y direcciones MAC del equipo mediante PowerShell (`Get-NetAdapter`) o `getmac`.

## Requisitos
- Windows 10 / Windows 11
- Python 3.8 o superior (incluye `tkinter` y `urllib` en la librería estándar, sin dependencias externas)

## Uso rápido
1. Conéctate a la red WiFi del ITLAC.
2. Ejecuta el script principal desde una terminal:
   ```bash
   python registro_wifi_itlac.py
   ```
   También puedes usar `ABRIR_REGISTRO_DIRECTO.bat` si tienes Python en tu `PATH`.
3. Selecciona tu adaptador de red WiFi, ingresa tus datos institucionales y envía el registro.

## Contenido del repositorio
- `registro_wifi_itlac.py`: Aplicación principal con interfaz gráfica en Tkinter.
- `ABRIR_REGISTRO_DIRECTO.bat` / `ABRIR_REGISTRO_WIFI.bat` / `ABRIR_REGISTRO_WIFI.vbs`: Lanzadores rápidos en Windows.
- `REGISTRO_WIFI_ITLAC.spec`: Especificación de PyInstaller por si deseas compilarlo a `.exe`.
- `Manual_registro_Wifi.pdf` y `REGISTRAR VARIABLE DE ENTORNO.pdf`: Documentación de apoyo.
