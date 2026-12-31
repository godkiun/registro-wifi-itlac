/*
 * Decompiled with CFR 0.152.
 */
package itlacrm;

import itlacrm.Itlac;
import itlacrm.aviso;
import itlacrm.getDatEQP;
import itlacrm.l;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;
import org.json.simple.JSONObject;
import org.json.simple.JSONValue;

public class sData
extends l {
    private static final String USER_AGENT = "Mozilla/5.0";
    static String osnombre = "";
    static String hostnombre = "";
    static String iphost = "";
    static String machost = "";

    public static void sendPost(String user, String pass, String edit) {
        getDatEQP gDat = new getDatEQP();
        osnombre = gDat.osName();
        hostnombre = gDat.nameHost();
        iphost = gDat.ipHost();
        machost = gDat.MacHostActualUso();
        JSONObject jsonObj = new JSONObject();
        jsonObj.put("usr", user);
        jsonObj.put("pss", pass);
        jsonObj.put("editar", edit);
        jsonObj.put("os", osnombre);
        jsonObj.put("host", hostnombre);
        jsonObj.put("ip", iphost);
        jsonObj.put("mac", machost);
        jsonObj.put("tipo_equipo", "ORDENADOR");
        LinkedList<JSONObject> l2 = new LinkedList<JSONObject>();
        l2.addAll(Arrays.asList(jsonObj));
        String jsonString = JSONValue.toJSONString(l2);
        System.out.println("JSON GENERADO:");
        System.out.println(jsonString);
        System.out.println("");
        try {
            String inputLine;
            jsonString = URLEncoder.encode(jsonString, "UTF-8");
            String url = "http://201.147.239.19/sii_ext/acceso_iv/wifi/xinf.php";
            URL obj = new URL(url);
            HttpURLConnection con = (HttpURLConnection)obj.openConnection();
            con.setRequestMethod("POST");
            con.setRequestProperty("User-Agent", USER_AGENT);
            con.setRequestProperty("Accept-Language", "en-US,en;q=0.5");
            String urlParameters = "json=" + jsonString;
            con.setDoOutput(true);
            DataOutputStream wr = new DataOutputStream(con.getOutputStream());
            wr.writeBytes(urlParameters);
            wr.flush();
            wr.close();
            int responseCode = con.getResponseCode();
            System.out.println("\nSending 'POST' request to URL : " + url);
            System.out.println("Post parameters : " + urlParameters);
            System.out.println("Response Code : " + responseCode);
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuffer response = new StringBuffer();
            String respuestadada = "";
            String respuestadada2 = "";
            String respuestadada3 = "";
            String respuestadada4 = "";
            String respuestadada5 = "";
            String respuestadada6 = "";
            Pattern pattern = Pattern.compile(".*Ya tiene Registrado un equipo.*");
            while ((inputLine = in.readLine()) != null) {
                boolean presencia5;
                boolean presencia4;
                boolean presencia3;
                boolean presencia2;
                boolean presencia;
                System.out.println("->:" + inputLine);
                response.append(inputLine);
                Matcher mm = pattern.matcher(inputLine);
                if (mm.matches()) {
                    respuestadada = mm.group();
                }
                if (presencia = inputLine.contains("Se actualizo")) {
                    respuestadada2 = inputLine;
                }
                if (presencia2 = inputLine.contains("Usuario no encontrado")) {
                    respuestadada3 = inputLine;
                }
                if (presencia3 = inputLine.contains("-->Alumno registrado l Se registro wifi l")) {
                    respuestadada4 = inputLine;
                }
                if (presencia4 = inputLine.contains("-->Se registro alumno l Se registro wifi l")) {
                    respuestadada5 = inputLine;
                }
                if (!(presencia5 = inputLine.contains("Informacion insuficiente"))) continue;
                respuestadada6 = inputLine;
            }
            in.close();
            if (!respuestadada.isEmpty()) {
                sData.activaEdicion(user, pass, "si_editar");
            }
            if (!respuestadada2.isEmpty()) {
                Itlac.esconder();
                new aviso().setVisible(true);
            }
            if (!respuestadada3.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Usuario no encontrado", "Alerta", 0);
            }
            if (!respuestadada4.isEmpty()) {
                JOptionPane.showMessageDialog(null, "-->Se registro wifi l\nPodr\u00e1s verificar si se te ha activado en el SII.\nEn el modulo -->INFORMACION ESCOLAR-->Registro Vehicular/Wifi.", "Alerta", 1);
            }
            if (!respuestadada5.isEmpty()) {
                JOptionPane.showMessageDialog(null, "-->Se registro wifi l\nPodr\u00e1s verificar si se te ha activado en el SII.\nEn el modulo -->INFORMACION ESCOLAR-->Registro Vehicular/Wifi.", "Alerta", 1);
            }
            if (!respuestadada6.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Informacion insuficiente", "Alerta", 1);
            }
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error de Conexion", "Alerta", 0);
        }
    }

    public static void activaEdicion(String user, String pass, String editar) {
        String message = "Ya tienes un equipo registrado. Lo puedes cambiar.\nUna vez que presiones Aceptar no podr\u00e1s revertir la informaci\u00f3n y  no\ntendr\u00e1s acceso a internet hasta previa confirmaci\u00f3n del Administrador de Redes.\nPodr\u00e1s verificar si se te ha activado en el SII.\nEn el modulo -->INFORMACION ESCOLAR-->Registro Vehicular/Wifi.";
        String title = " \u00bfDeseas Actualizar los Datos?";
        int reply = JOptionPane.showConfirmDialog(null, message, title, 0);
        if (reply == 0) {
            sData.sendPost(user, pass, editar);
        }
    }

    public static void sendGet() {
        getDatEQP gDat = new getDatEQP();
        osnombre = gDat.osName();
        hostnombre = gDat.nameHost();
        iphost = gDat.ipHost();
        machost = gDat.MacHostActualUso();
        JSONObject jsonObj = new JSONObject();
        jsonObj.put("usr", "09560034");
        jsonObj.put("pss", "4690");
        jsonObj.put("os", osnombre);
        jsonObj.put("host", hostnombre);
        jsonObj.put("ip", iphost);
        jsonObj.put("mac", machost);
        jsonObj.put("tipo_equipo", "ORDENADOR");
        LinkedList<JSONObject> l2 = new LinkedList<JSONObject>();
        l2.addAll(Arrays.asList(jsonObj));
        String jsonString = JSONValue.toJSONString(l2);
        System.out.println("JSON GENERADO:");
        System.out.println(jsonString);
        System.out.println("");
        try {
            String inputLine;
            jsonString = URLEncoder.encode(jsonString, "UTF-8");
            String url = "http://201.147.239.19/sii_ext/acceso_iv/wifi/xin.php?json=" + jsonString;
            URL obj = new URL(url);
            HttpURLConnection con = (HttpURLConnection)obj.openConnection();
            con.setRequestMethod("GET");
            con.setRequestProperty("User-Agent", USER_AGENT);
            int responseCode = con.getResponseCode();
            System.out.println("\nSending 'GET' request to URL : " + url);
            System.out.println("Response Code : " + responseCode);
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuffer response = new StringBuffer();
            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();
            System.out.println(response.toString());
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
