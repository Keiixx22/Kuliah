import java.awt.Color;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.SwingUtilities;

public class Warna {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Tugas 2");
            JMenuBar menuBar = new JMenuBar();
            JMenu menu = new JMenu("Ubah Warna");

            String[] nama = {"Merah", "Kuning", "Hijau"};
            Color[] warna = {Color.RED, Color.YELLOW, Color.GREEN};
            
            ButtonGroup group = new ButtonGroup();

            for (int i = 0; i < nama.length; i++) {
                JCheckBoxMenuItem item = new JCheckBoxMenuItem(nama[i]);
                Color dipilih = warna[i];
                item.addActionListener(e -> frame.getContentPane().setBackground(dipilih));
                group.add(item);
                menu.add(item);
            }

            menuBar.add(menu);
            frame.setJMenuBar(menuBar);
            frame.setSize(400, 300);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}