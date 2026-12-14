import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Tugas {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Tugas 1");
            JPanel panel = new JPanel();

            JLabel pernyataan = new JLabel("Modul Praktikum Pemrograman Berorientasi Objek jelas dan mudah");

            String[] pilihan = {
                "Sangat tidak setuju",
                "Tidak setuju",
                "Kurang setuju",
                "Setuju",
                "Sangat Setuju"
            };
            JComboBox<String> comboBox = new JComboBox<>(pilihan);

            panel.add(pernyataan);
            panel.add(comboBox);

            frame.add(panel);
            frame.setSize(450, 200);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}