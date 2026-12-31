package itlacrm;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Enumeration;

public class getDatEQP {
    InetAddress ip;

    public String osName() {
        String osname = "";
        osname = System.getProperty("os.name").toLowerCase();
        System.out.println("SO : " + osname);
        return osname;
    }

    public String nameHost() {
        String hostname = "";
        try {
            hostname = InetAddress.getLocalHost().getHostName();
            System.out.println("Nombre del host : " + hostname);
        }
        catch (UnknownHostException e) {
            hostname = "Error UnknownHostException";
        }
        return hostname;
    }

    public String ipHost() {
        String iphost = "";
        try {
            this.ip = InetAddress.getLocalHost();
            iphost = this.ip.getHostAddress();
            System.out.println("IP ACTUAL : " + iphost);
        }
        catch (UnknownHostException e) {
            iphost = "Error UnknownHostException";
        }
        return iphost;
    }

    public String MacHostActualUso() {
        String machost = "";
        try {
            if (this.ip == null) {
                this.ipHost();
            }
            NetworkInterface network = null;
            if (this.ip != null) {
                try {
                    network = NetworkInterface.getByInetAddress(this.ip);
                } catch (Exception ignored) {}
            }
            if (network == null || network.getHardwareAddress() == null) {
                Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
                while (interfaces.hasMoreElements()) {
                    NetworkInterface n = interfaces.nextElement();
                    if (!n.isLoopback() && n.isUp() && n.getHardwareAddress() != null) {
                        network = n;
                        break;
                    }
                }
            }
            if (network != null) {
                byte[] mac = network.getHardwareAddress();
                if (mac != null) {
                    System.out.print("MAC ACTUAL  : ");
                    StringBuilder sb = new StringBuilder();
                    int i = 0;
                    while (i < mac.length) {
                        sb.append(String.format("%02X%s", mac[i], i < mac.length - 1 ? "-" : ""));
                        ++i;
                    }
                    System.out.println(sb.toString());
                    machost = sb.toString();
                }
            }
        }
        catch (Exception e) {
            machost = "Error SocketException";
        }
        return machost;
    }
}
