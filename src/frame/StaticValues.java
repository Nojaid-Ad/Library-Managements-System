package frame;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.Color;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class StaticValues {

    public static Color backgroundColor;
    public static Color cardColor;

    public static Color secondBackgroundColor;
    public static Color foregroundColor;

    public static Color hover;
    public static Color pressed;
    public static Color tableRowColor;
    public static Color hintColor;
    public static Color tableRow2Color;
    public static Color iconBackgrounColor;
    public static Color typingColor;
    public static Color borderColor;
    public static boolean isDarkMode = false;

    public static void changeTheme(boolean isPressed) {

        if (isPressed) {
            isDarkMode = !isDarkMode;
            DBConnection.updateThemeSetting(isDarkMode);
        }

        if (isDarkMode) {
            try {

                UIManager.setLookAndFeel(new FlatDarkLaf());
            } catch (UnsupportedLookAndFeelException e) {
                e.printStackTrace();
            }

            backgroundColor = new Color(0x1E1E1E);
            cardColor = new Color(0x2D2D30);
            secondBackgroundColor = new Color(0x252526);
            foregroundColor = Color.white;
            hover = new Color(0x3C3F41);
            pressed = new Color(0xFF3B5E96);
            tableRowColor = new Color(0x2A2D2E);
            tableRow2Color = new Color(0x1E1E1E);
            hintColor = new Color(0xBBBBBB);
            iconBackgrounColor = new Color(0x46494b);
            borderColor = new Color(59, 94, 150, 180);
            typingColor = Color.white;
        } else {
            try {

                UIManager.setLookAndFeel(new FlatLightLaf());
            } catch (UnsupportedLookAndFeelException e) {
                e.printStackTrace();
            }
            backgroundColor = new Color(0xFF3B5E96);
            cardColor = new Color(202, 202, 202);
            borderColor = new Color(0xFF3B5E96);
            secondBackgroundColor = new Color(0xeeeeee);
            foregroundColor = Color.black;

            hover = new Color(0xFF2D4B7D);
            pressed = new Color(0xFF1F355B);
            tableRowColor = new Color(0xE1E7F4);
            hintColor = Color.gray;
            tableRow2Color = Color.white;
            iconBackgrounColor = Color.white;
            typingColor = Color.black;
        }
    }
}
