import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    void main() {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            } catch (Exception e) {
                System.err.println("Nimbus tidak tersedia: " + e.getMessage());
            }
            new StartFrame().setVisible(true);
        });
    }
}