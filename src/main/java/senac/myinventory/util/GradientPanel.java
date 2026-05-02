package senac.myinventory.util;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

public class GradientPanel extends JPanel {

    public void GradientPanel() {
    }

    public GradientPanel() {
        super();

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        int width = getWidth();
        int height = getHeight();

        Color color1 = new Color(87, 188, 251);
        Color color2 = new Color(57, 138, 188);

        GradientPaint gp = new GradientPaint(0, 0, color1, 180, height, color2);
        g2.setPaint(gp);
        g2.fillRect(0, 0, width, height);
    }
}
