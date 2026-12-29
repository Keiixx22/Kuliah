import javax.swing.*;
import java.awt.*;
import java.util.function.DoubleBinaryOperator;

public class FormKalkulator extends JFrame {
    private JTextField txtAngka1 = new JTextField();
    private JTextField txtAngka2 = new JTextField();
    private JLabel lblHasil = new JLabel("Hasil: 0");

    public FormKalkulator() {
        setTitle("Kalkulator");
        setSize(350, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 8, 8));

        JButton btnTambah = new JButton("+");
        JButton btnKurang = new JButton("-");
        JButton btnKali = new JButton("x");
        JButton btnBagi = new JButton("/");
        JButton btnReset = new JButton("Reset");

        add(new JLabel("Bilangan 1")); add(new JLabel("Bilangan 2"));
        add(txtAngka1);                add(txtAngka2);
        add(btnTambah);                add(btnKurang);
        add(btnKali);                  add(btnBagi);
        add(btnReset);                 add(lblHasil);

        btnTambah.addActionListener(e -> hitung((a, b) -> a + b));
        btnKurang.addActionListener(e -> hitung((a, b) -> a - b));
        btnKali.addActionListener(e -> hitung((a, b) -> a * b));
        btnBagi.addActionListener(e -> hitung((a, b) -> a / b));
        btnReset.addActionListener(e -> {
            txtAngka1.setText("");
            txtAngka2.setText("");
            lblHasil.setText("Hasil: 0");
            txtAngka1.requestFocus();
        });
    }

    private void hitung(DoubleBinaryOperator operasi) {
        try {
            double a = Double.parseDouble(txtAngka1.getText());
            double b = Double.parseDouble(txtAngka2.getText());
            double hasil = operasi.applyAsDouble(a, b);
            if (!Double.isFinite(hasil)) {
                JOptionPane.showMessageDialog(this, "Tidak bisa dibagi dengan nol!");
                return;
            }
            lblHasil.setText("Hasil: " + hasil);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Masukkan angka yang valid!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormKalkulator().setVisible(true));
    }
}