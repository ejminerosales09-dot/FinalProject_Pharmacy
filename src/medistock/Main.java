package medistock;

import javax.swing.SwingUtilities;
import medistockGui.LoginFrame;
import medistockGui.MediTheme;

public class Main {
    public static void main(String[] args) {
        MediTheme.install();
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
