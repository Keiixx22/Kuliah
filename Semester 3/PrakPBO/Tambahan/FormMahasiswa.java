import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class FormMahasiswa extends JFrame {
    private JTextField txtNim = new JTextField();
    private JTextField txtNama = new JTextField();
    private JTextField txtJurusan = new JTextField();
    private DefaultTableModel model =
            new DefaultTableModel(new String[]{"NIM", "Nama", "Jurusan"}, 0);
    private JTable table = new JTable(model);
    private MahasiswaDAO dao = new MahasiswaDAO();

    public FormMahasiswa() {
        setTitle("Praktikum PBO - Data Mahasiswa");
        setSize(550, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelForm = new JPanel(new GridLayout(4, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelForm.add(new JLabel("NIM:"));     panelForm.add(txtNim);
        panelForm.add(new JLabel("Nama:"));    panelForm.add(txtNama);
        panelForm.add(new JLabel("Jurusan:")); panelForm.add(txtJurusan);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnSimpan = new JButton("Simpan");
        JButton btnEdit = new JButton("Edit");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset");
        panelTombol.add(btnSimpan);
        panelTombol.add(btnEdit);
        panelTombol.add(btnHapus);
        panelTombol.add(btnReset);

        panelForm.add(new JLabel("Aksi:"));    panelForm.add(panelTombol);

        add(panelForm, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnSimpan.addActionListener(e -> aksi(() -> dao.insert(getInput()), "Tersimpan!"));
        btnEdit.addActionListener(e -> aksi(() -> dao.update(getInput()), "Diubah!"));
        btnHapus.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this, "Hapus data?", "Konfirmasi", 0) == 0)
                aksi(() -> dao.delete(txtNim.getText()), "Dihapus!");
        });
        btnReset.addActionListener(e -> resetForm());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int r = table.getSelectedRow();
                if (r != -1) {
                    txtNim.setText(model.getValueAt(r, 0).toString());
                    txtNama.setText(model.getValueAt(r, 1).toString());
                    txtJurusan.setText(model.getValueAt(r, 2).toString());
                    txtNim.setEditable(false);
                }
            }
        });

        tampilData();
    }

    private interface AksiDB { void jalankan() throws Exception; }

    private void aksi(AksiDB proses, String pesanSukses) {
        try {
            proses.jalankan();
            JOptionPane.showMessageDialog(this, "Data Berhasil " + pesanSukses);
            tampilData();
            resetForm();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private Mahasiswa getInput() {
        return new Mahasiswa(txtNim.getText(), txtNama.getText(), txtJurusan.getText());
    }

    private void tampilData() {
        model.setRowCount(0);
        try {
            for (Mahasiswa m : dao.getAll()) {
                model.addRow(new Object[]{m.getNim(), m.getNama(), m.getJurusan()});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + ex.getMessage());
        }
    }

    private void resetForm() {
        txtNim.setText("");
        txtNama.setText("");
        txtJurusan.setText("");
        txtNim.setEditable(true);
        txtNim.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormMahasiswa().setVisible(true));
    }
}