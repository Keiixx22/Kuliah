import java.awt.*;
import javax.swing.*;

public class StartFrame extends JFrame {
    private final JTextField namaField = new JTextField();
    private final JRadioButton warrior = new JRadioButton("Warrior (HP 120, MP 30, ATK 16)", true);
    private final JRadioButton mage = new JRadioButton("Mage (HP 85, MP 80, ATK 20)", true);
    private final JRadioButton assassin = new JRadioButton("Assassin (HP 100, MP 50, ATK 18)", true);

    public StartFrame() {
        super("Turn-Based UMS RPG");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel judul = new JLabel("Turn-Based Dungeon RPG", SwingConstants.CENTER);
        judul.setFont(judul.getFont().deriveFont(Font.BOLD, 22f));
        add(judul, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(0,1,0,4));
        form.setBorder(BorderFactory.createEmptyBorder(10,30,10,30));
        form.add(new JLabel("Nama Karakter: "));
        form.add(namaField);
        ButtonGroup grup = new ButtonGroup();
        for (JRadioButton r : new JRadioButton[] {warrior, mage, assassin}) {
            grup.add(r);
            form.add(r);
        }
        add(form, BorderLayout.CENTER);

        JButton mulai = new JButton("Mulai Adventure");
        mulai.addActionListener(e -> mulai());
        add(mulai, BorderLayout.SOUTH);
    }

    private void mulai() {
        String nama = namaField.getText().trim();
        if(nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama tidak boleh kosong!");
            return;
        }
        Hero hero = mage.isSelected() ? new Mage(nama) : assassin.isSelected() ? new Assassin(nama) : new Warrior(nama);
        dispose();
        new BattleFrame(hero).setVisible(true);
    }
}
