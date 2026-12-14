import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public class DemoRadio {
    public static void main(String[] args) {
        Utama u = new Utama();
        u.setSize(1000, 1000);

        JRadioButton[] teams = new JRadioButton[5]; // 5 options
        teams[0] = new JRadioButton("Sangat Tidak Setuju");
        teams[1] = new JRadioButton("Tidak Setuju");
        teams[2] = new JRadioButton("Kurang Setuju");
        teams[3] = new JRadioButton("Setuju", true);
        teams[4] = new JRadioButton("Sangat Setuju");

        JPanel panel = new JPanel();
        JLabel pernyataan = new JLabel("Modul Praktikum Pemrograman Berorientasi Objek Jelas dan mudah.");
        panel.add(pernyataan);

        ButtonGroup group = new ButtonGroup();
        for (int i = 0; i < teams.length; i++) {
            group.add(teams[i]); // use i, not 1
            panel.add(teams[i]);
        }

        u.add(panel);
        u.setVisible(true);
    }
}