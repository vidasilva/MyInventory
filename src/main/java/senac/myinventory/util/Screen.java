package senac.myinventory.util;

import java.awt.Dimension;
import java.awt.Toolkit;
import javax.swing.JFrame;

public class Screen {

    public static void fullScreen(JFrame frame) {
        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        frame.setSize(dimension);
    }
}
