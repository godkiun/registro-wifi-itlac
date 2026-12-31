/*
 * Decompiled with CFR 0.152.
 */
package itlacrm;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class test {
    public static void main(String[] args) throws IOException {
        String command = "ipconfig /all";
        Process p = Runtime.getRuntime().exec(command);
        BufferedReader inn = new BufferedReader(new InputStreamReader(p.getInputStream()));
        Pattern pattern = Pattern.compile(".*Direcci\u00ef\u00bf\u00bdn f\u00ef\u00bf\u00bdsica.*: (.*)");
        while (true) {
            String line = inn.readLine();
            System.out.println("cad:" + line);
            if (line == null) break;
            Matcher mm = pattern.matcher(line);
            if (!mm.matches()) continue;
            System.out.println(mm.group(1));
        }
    }
}
