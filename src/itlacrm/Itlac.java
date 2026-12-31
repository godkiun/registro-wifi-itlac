/*
 * Decompiled with CFR 0.152.
 */
package itlacrm;


import itlacrm.ClaseAdaptada;
import itlacrm.Imagen;
import itlacrm.getDatEQP;
import itlacrm.sData;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.Normalizer;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class Itlac
extends JFrame {
    static Itlac inicia;
    private JPasswordField cpass;
    private JButton jButton1;
    private JButton jButton2;
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JPanel jpa;
    private JPanel jpi;
    private JTextField nocontrol;

    public Itlac() {
        this.initComponents();
        ClaseAdaptada objPanel = new ClaseAdaptada();
        objPanel.setSize(this.getContentPane().getWidth(), this.getContentPane().getHeight());
        this.getContentPane().add(objPanel);
        this.getContentPane().validate();
        Imagen Imagen2 = new Imagen(this.jpa.getWidth(), this.jpa.getHeight());
        this.jpa.add(Imagen2);
        this.jpa.repaint();
        this.setLocationRelativeTo(null);
        try { this.setOpacity(0.8f); } catch (Throwable t) {}
    }

    @Override
    public Image getIconImage() {
        Image retValue = Toolkit.getDefaultToolkit().getImage(this.getClass().getResource("/img/itlac.png"));
        return retValue;
    }

    private void initComponents() {
        this.jpi = new JPanel();
        this.jpa = new JPanel();
        this.jLabel1 = new JLabel();
        this.jLabel2 = new JLabel();
        this.nocontrol = new JTextField();
        this.cpass = new JPasswordField();
        this.jButton1 = new JButton();
        this.jButton2 = new JButton();
        this.setDefaultCloseOperation(3);
        this.setTitle("INSTITUTO TECNOLOGICO DE LAZARO CARDENAS MICHOACAN");
        this.setIconImage(this.getIconImage());
        this.setUndecorated(true);
        this.setResizable(false);
        this.jpi.setBorder(BorderFactory.createTitledBorder(null, "ITLAC", 2, 1, new Font("Dialog", 1, 14)));
        this.jpa.setBorder(BorderFactory.createTitledBorder("Acceso"));
        this.jLabel1.setFont(new Font("Dialog", 1, 11));
        this.jLabel1.setForeground(new Color(255, 255, 255));
        this.jLabel1.setText("NUMERO DE CONTROL: ");
        this.jLabel2.setBackground(new Color(255, 255, 255));
        this.jLabel2.setFont(new Font("Dialog", 1, 11));
        this.jLabel2.setForeground(new Color(255, 255, 255));
        this.jLabel2.setText("CONTRASE\u00c3\u2018A:");
        this.jButton1.setText("Aceptar");
        this.jButton1.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent evt) {
                Itlac.this.jButton1ActionPerformed(evt);
            }
        });
        GroupLayout jpaLayout = new GroupLayout(this.jpa);
        this.jpa.setLayout(jpaLayout);
        jpaLayout.setHorizontalGroup(jpaLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(jpaLayout.createSequentialGroup().addContainerGap().addGroup(jpaLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(this.jLabel1, -1, -1, Short.MAX_VALUE).addComponent(this.jLabel2, -1, -1, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(jpaLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.jButton1, GroupLayout.Alignment.TRAILING, -1, 144, Short.MAX_VALUE).addGroup(jpaLayout.createSequentialGroup().addGroup(jpaLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(this.cpass, -1, 143, Short.MAX_VALUE).addComponent(this.nocontrol)).addGap(0, 0, Short.MAX_VALUE))).addContainerGap()));
        jpaLayout.setVerticalGroup(jpaLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(jpaLayout.createSequentialGroup().addContainerGap().addGroup(jpaLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.jLabel1).addComponent(this.nocontrol, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(jpaLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.jLabel2).addComponent(this.cpass, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, Short.MAX_VALUE).addComponent(this.jButton1)));
        GroupLayout jpiLayout = new GroupLayout(this.jpi);
        this.jpi.setLayout(jpiLayout);
        jpiLayout.setHorizontalGroup(jpiLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(jpiLayout.createSequentialGroup().addContainerGap().addComponent(this.jpa, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        jpiLayout.setVerticalGroup(jpiLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(jpiLayout.createSequentialGroup().addContainerGap().addComponent(this.jpa, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.jButton2.setBackground(new Color(102, 0, 0));
        this.jButton2.setFont(new Font("Felix Titling", 1, 11));
        this.jButton2.setForeground(new Color(102, 0, 0));
        this.jButton2.setText("X");
        this.jButton2.setBorder(BorderFactory.createLineBorder(new Color(102, 0, 0)));
        this.jButton2.setBorderPainted(false);
        this.jButton2.setContentAreaFilled(false);
        this.jButton2.setCursor(new Cursor(0));
        this.jButton2.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent evt) {
                Itlac.this.jButton2ActionPerformed(evt);
            }
        });
        GroupLayout layout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addContainerGap().addComponent(this.jpi, -1, -1, Short.MAX_VALUE).addContainerGap(-1, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup().addGap(0, 0, Short.MAX_VALUE).addComponent(this.jButton2, -2, 56, -2)));
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(this.jButton2, -2, 24, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.jpi, -1, -1, Short.MAX_VALUE).addContainerGap(-1, Short.MAX_VALUE)));
        this.pack();
    }

    private void jButton2ActionPerformed(ActionEvent evt) {
        System.exit(0);
    }

    private void jButton1ActionPerformed(ActionEvent evt) {
        String snocontrol = this.nocontrol.getText();
        String ccontra = this.cpass.getText();
        if (!snocontrol.isEmpty() && !ccontra.isEmpty()) {
            System.out.println(snocontrol);
            getDatEQP gDat = new getDatEQP();
            String iphost = gDat.ipHost();
            String macd = gDat.MacHostActualUso();
            if (macd.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "No se encontro ninguna direccion MAC");
            } else {
                JOptionPane.showMessageDialog(this, "Numero de control: " + Itlac.remove1(snocontrol) + " \nMAC:" + macd);
                sData.sendPost(Itlac.remove1(snocontrol), Itlac.remove1(ccontra), "no_editar");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Completar los datos", "INFORMACION", 1);
        }
    }

    public static void esconder() {
        inicia.dispose();
    }

    public static String remove2(String input) {
        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{ASCII}+");
        return pattern.matcher(normalized).replaceAll("");
    }

    public static String remove1(String input) {
        String original = "\u00e1\u00e0\u00e4\u00e9\u00e8\u00eb\u00ed\u00ec\u00ef\u00f3\u00f2\u00f6\u00fa\u00f9u\u00f1\u00c1\u00c0\u00c4\u00c9\u00c8\u00cb\u00cd\u00cc\u00cf\u00d3\u00d2\u00d6\u00da\u00d9\u00dc\u00d1\u00e7\u00c7'=<>";
        String ascii = "aaaeeeiiiooouuunAAAEEEIIIOOOUUUNcC0000";
        String output = input;
        int i = 0;
        while (i < original.length()) {
            output = output.replace(original.charAt(i), ascii.charAt(i));
            ++i;
        }
        return output;
    }

    public static void main(String[] args) {
        try {
            UIManager.LookAndFeelInfo[] lookAndFeelInfoArray = UIManager.getInstalledLookAndFeels();
            int n = lookAndFeelInfoArray.length;
            int n2 = 0;
            while (n2 < n) {
                UIManager.LookAndFeelInfo info = lookAndFeelInfoArray[n2];
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
                ++n2;
            }
        }
        catch (ClassNotFoundException ex) {
            Logger.getLogger(Itlac.class.getName()).log(Level.SEVERE, null, ex);
        }
        catch (InstantiationException ex) {
            Logger.getLogger(Itlac.class.getName()).log(Level.SEVERE, null, ex);
        }
        catch (IllegalAccessException ex) {
            Logger.getLogger(Itlac.class.getName()).log(Level.SEVERE, null, ex);
        }
        catch (UnsupportedLookAndFeelException ex) {
            Logger.getLogger(Itlac.class.getName()).log(Level.SEVERE, null, ex);
        }
        EventQueue.invokeLater(new Runnable(){

            @Override
            public void run() {
                inicia = new Itlac();
                inicia.setVisible(true);
            }
        });
    }
}
