import java.awt.Container;
import javax.swing.JButton;

public class FrameA extends javax.swing.JFrame {
    public FrameA() {
        super("Frame dan Button");
        setSize(100, 50);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
    }
    void main() {
        FrameA fa = new FrameA();
        Container kontainer = fa.getContentPane();
        JButton jbtOK = new JButton("OK");
        kontainer.add(jbtOK);
    }
}