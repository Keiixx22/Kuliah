import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class DemoTextField {
    void main() {
        Utama u = new Utama();
        JLabel nama = new JLabel("Nama: ");
        JLabel password = new JLabel("Passowrd: ");
        JTextField inputNama = new JTextField(15);
        JPasswordField inputpsw = new JPasswordField(15);
        JPanel panel = new JPanel();
        panel.add(nama);
        panel.add(inputNama);
        panel.add(inputpsw);
        u.add(panel);
    }
}