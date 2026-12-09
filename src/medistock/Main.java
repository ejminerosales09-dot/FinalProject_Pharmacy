package medistock;

import javax.swing.SwingUtilities;
import medistockGui.Login;

public class Main {
    public static void main(String[] args) {
        com.formdev.flatlaf.FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> new Login().setVisible(true));
    }
}
