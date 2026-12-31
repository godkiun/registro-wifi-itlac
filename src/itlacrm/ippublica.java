/*
 * Decompiled with CFR 0.152.
 */
package itlacrm;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class ippublica {
    private String publicIP = null;

    public static void main(String[] args) throws MalformedURLException, IOException {
        URL whatismyip = new URL("http://checkip.amazonaws.com");
        BufferedReader in = new BufferedReader(new InputStreamReader(whatismyip.openStream()));
        String ip = in.readLine();
        System.out.println(ip);
        new ippublica();
    }

    public void IP() {
        try {
            URL ipAdress = new URL("http://myexternalip.com/raw");
            BufferedReader in = new BufferedReader(new InputStreamReader(ipAdress.openStream()));
            String ip = in.readLine();
            System.out.println(ip);
        }
        catch (MalformedURLException e) {
            e.printStackTrace();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ippublica() {
        try {
            String line;
            URL tempURL = new URL("http://whatismyip.org/");
            HttpURLConnection tempConn = (HttpURLConnection)tempURL.openConnection();
            InputStream tempInStream = tempConn.getInputStream();
            InputStreamReader tempIsr = new InputStreamReader(tempInStream);
            BufferedReader tempBr = new BufferedReader(tempIsr);
            do {
                line = tempBr.readLine();
                System.out.println("cad:" + line);
            } while (line != null);
            tempBr.close();
            tempInStream.close();
        }
        catch (Exception ex) {
            this.publicIP = "<No es posible resolver la direccion IP>";
        }
        System.out.println("Mi IP Publica es " + this.publicIP);
    }
}
