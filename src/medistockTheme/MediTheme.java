package medistockTheme;

import com.formdev.flatlaf.FlatLightLaf;
import java.awt.Insets;
import javax.swing.UIManager;


public final class MediTheme {

    private MediTheme() {
    }

    public static void install() {
        FlatLightLaf.setup();

        // Rounded corners.
        UIManager.put("Component.arc", 10);
        UIManager.put("Button.arc", 9);
        UIManager.put("TextComponent.arc", 8);
        UIManager.put("Component.focusWidth", 1);
        UIManager.put("Component.innerFocusWidth", 1);

        // MediStock blue accent
        UIManager.put("Component.accentColor", MediColor.BLUE);

        // Slim scrollbars 
        UIManager.put("ScrollBar.width", 10);
        UIManager.put("ScrollBar.thumbArc", 999);
        UIManager.put("ScrollBar.thumbInsets", new Insets(2, 2, 2, 2));
    }
}
