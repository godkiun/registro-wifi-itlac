/*
 * Decompiled with CFR 0.152.
 */
package itlacrm;

import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class Imagen
extends JPanel {
    public Imagen(int ancho, int alto) {
        this.setSize(ancho, alto);
    }

    @Override
    public void paint(Graphics grafico) {
        Dimension height = this.getSize();
        ImageIcon Img = new ImageIcon(this.getClass().getResource("/img/azu.jpeg"));
        grafico.drawImage(Img.getImage(), 0, 0, height.width, height.height, null);
        this.setOpaque(false);
        super.paintComponent(grafico);
    }
}
