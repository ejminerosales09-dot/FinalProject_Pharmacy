package medistock;

import javax.swing.SwingUtilities;
import medistockGui.LoginFrame;
import medistockTheme.MediTheme;

public class Main {
    public static void main(String[] args) {
        MediTheme.install();
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
