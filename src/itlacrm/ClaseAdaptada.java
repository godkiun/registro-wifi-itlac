/*
 * Decompiled with CFR 0.152.
 */
package itlacrm;

import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class ClaseAdaptada
extends JPanel {
    @Override
    public void paintComponent(Graphics g) {
        Dimension tam = this.getSize();
        ImageIcon imagen = new ImageIcon(this.getClass().getResource("/img/azul.jpg"));
        g.drawImage(imagen.getImage(), 0, 0, tam.width, tam.height, null);
        this.setOpaque(false);
        super.paintComponents(g);
    }
}
