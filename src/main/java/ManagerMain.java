import GUI.MANAGER.Login;

import javax.swing.*;

public class ManagerMain {


    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(() -> new Login().setVisible(true));
    }
}