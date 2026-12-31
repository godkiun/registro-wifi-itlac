/*
 * Decompiled with CFR 0.152.
 */
package itlacrm;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;

public class ItlacRM {
    public static void main(String[] args) {
        try {
            String OS = System.getProperty("os.name").toLowerCase();
            System.out.println("SO : " + OS);
            String canonicalHostName = InetAddress.getLocalHost().getCanonicalHostName();
            System.out.println("Nombre del host : " + canonicalHostName);
            String hostname = InetAddress.getLocalHost().getHostName();
            System.out.println("Nombre del host : " + hostname);
            String domain = "www.lawebdelprogramador.com";
            InetAddress address2 = InetAddress.getByName(domain);
            byte[] IP = address2.getAddress();
            System.out.print("IP del dominio " + domain + " : ");
            int index = 0;
            while (index < IP.length) {
                if (index > 0) {
                    System.out.print(".");
                }
                System.out.print(IP[index] & 0xFF);
                ++index;
            }
            System.out.println("");
            InetAddress ip = InetAddress.getLocalHost();
            System.out.println("IP ACTUAL : " + ip.getHostAddress());
            NetworkInterface network = NetworkInterface.getByInetAddress(ip);
            byte[] mac = network.getHardwareAddress();
            System.out.print("MAC ACTUAL  : ");
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (i < mac.length) {
                sb.append(String.format("%02X%s", mac[i], i < mac.length - 1 ? "-" : ""));
                ++i;
            }
            System.out.println(sb.toString());
        }
        catch (UnknownHostException e) {
            e.printStackTrace();
        }
        catch (SocketException e) {
            e.printStackTrace();
        }
    }
}
