
package lk.dark.filmdark.util;


import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class AppIconUtil {
    
    private static Image appIcon;
    
    static {
        try {
            URL iconPath = AppIconUtil.class.getResource("/lk/dark/filmdark/img/App.png");
            ImageIcon icon = new ImageIcon(iconPath);
            AppIconUtil.appIcon = icon.getImage();
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(null, "Invalid icon path...");
        }
    }

  

    public static void applyIcon(JFrame frame) {
        if (frame != null) {
            frame.setIconImage(appIcon);
        }
    }

    public static void applyIcon() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
