package senac.myinventory.util;

import java.awt.Graphics;
import java.awt.Shape;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JTextField;

public class RoundTextField extends JTextField {

    private static final int ARC_WIDTH = 15;
    private static final int ARC_HEIGHT = 15;
    private Shape shape;

    public RoundTextField() {
        this(0);
    }

    public RoundTextField(int size) {
        super(size);
        setOpaque(false); // Ensure background is painted correctly
    }

    protected void paintBorder(Graphics g) {
        g.setColor(getForeground());
        g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, ARC_WIDTH, ARC_HEIGHT);
    }

    public boolean contains(int x, int y) {
        if (shape == null || !shape.getBounds().equals(getBounds())) {
            shape = new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, ARC_WIDTH, ARC_HEIGHT);
        }
        return shape.contains(x, y);
    }
}
