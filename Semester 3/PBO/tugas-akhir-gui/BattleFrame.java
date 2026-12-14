import java.awt.*;
import javax.swing.*;

public class BattleFrame extends JFrame {
    private final Hero player;
    private Monster musuh = new Monster("Goblin", 70, 10);
    private int stage = 1;
    private int giliranMusuh = 0;
    private JButton tombolPotion;

    private final JLabel header = new JLabel("", SwingConstants.CENTER);
    private final JLabel heroNama = new JLabel();
    private final JProgressBar heroHp = new JProgressBar();
    private final JProgressBar heroMp = new JProgressBar();
    private final JLabel potion = new JLabel();
    private final JLabel musuhNama = new JLabel();
    private final JLabel musuhTipe = new JLabel();
    private final JProgressBar musuhHp = new JProgressBar();
    private final JTextArea log = new JTextArea();

    public BattleFrame(Hero player) {
        super("Arena Pertarungan");
        this.player = player;
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(header, BorderLayout.NORTH);

        JPanel karakter = new JPanel(new GridLayout(1, 2, 10, 0));
        karakter.add(panel(heroNama, heroHp, heroMp, potion));
        karakter.add(panel(musuhNama, musuhTipe, musuhHp));

        log.setEditable(false);
        log.setLineWrap(true);
        log.setWrapStyleWord(true);

        JPanel tengah = new JPanel(new GridLayout(2, 1, 0, 10));
        tengah.add(karakter);
        tengah.add(new JScrollPane(log));
        add(tengah, BorderLayout.CENTER);
        
        JPanel aksi = new JPanel(new GridLayout(1, 4, 5, 0));
        aksi.add(tombol("Attack", this::attack));
        aksi.add(tombol("Skill", this::skill));
        tombolPotion = tombol("Potion", this::potion);
        aksi.add(tombolPotion);
        aksi.add(tombol("Defend", this::defend));
        add(aksi, BorderLayout.SOUTH);

        refresh();
    }

    private void refresh() {
        header.setText("STAGE " + stage + " / 3 - " + musuh.getNama().toUpperCase());
        heroNama.setText(player.getNama() + " (" + player.getClass().getSimpleName() +")");
        isi(heroHp, "HP", player.getHp(), player.getMaxHp());
        isi(heroMp, "MP", player.getMp(), player.getMaxMp());
        potion.setText("Potion: " + player.getJumlahPotion());
        tombolPotion.setEnabled(player.getJumlahPotion() > 0);
        musuhNama.setText(musuh.getNama());
        musuhTipe.setText(musuh instanceof BossMonster ? "Boss" : "Normal");
        isi(musuhHp, "HP", musuh.getHp(), musuh.getMaxHp());
    }

    private void attack() {
        catat(player.getNama() + " menyerang: " + player.serang(musuh) + " damage.");
        selesaiGiliran();
    }

    private void skill() {
        int damage = player.pakaiSkill(musuh);
        if(damage < 0) {
            catat("MP tidak cukup!");
            return;
        }
        catat(player.getNamaSkill() + ": " + damage + " damage.");
        selesaiGiliran();
    }

    private void potion() {
        if (!player.minumPotion()) return;
        catat(player.getNama() + " minum potion (+35 HP).");
        selesaiGiliran();
    }

    private void defend() {
        player.bertahan();
        catat(player.getNama() + " bertahan (+10 MP).");
        selesaiGiliran();
    }

    private void selesaiGiliran() {
        if (musuh.masihHidup()) balasMusuh();
        refresh();
        if (!player.masihHidup()) {
            akhiriGame("Game Over! Kamu dikalahkan " + musuh.getNama() + ".");
        } else if (!musuh.masihHidup()) {
            menang();
        }
    }

    private void balasMusuh() {
        giliranMusuh++;
        if(musuh instanceof BossMonster boss && giliranMusuh % 3 == 0 ) {
            catat(boss.getNamaSkill() + "! " + boss.pakaiSkill(player) + " damage.");
        } else {
            catat(musuh.getNama() + " menyerang: " + musuh.serang(player) + " damage.");
        }
    }

    private void menang() {
        if(stage == 3) {
            akhiriGame("Selamat, " + player.getNama() + "! " + musuh.getNama() + " berhasil dikalahkan.");
            return;
        }
        JOptionPane.showMessageDialog(this, musuh.getNama() + " kalah! HP +20, MP +15.");
        player.heal(20);
        player.pulihkanMp(15);
        stage++;
        musuh = stage == 2 ? new Monster("Orc Warrior", 110, 14) : new BossMonster("Dragon King", 160, 18);
        giliranMusuh = 0;
        catat("== Stage " + stage + ": " + musuh.getNama() + " muncul! ==");
        refresh();
    }

    private void akhiriGame(String pesan) {
        String[] pilihan = {"Main Lagi", "Keluar"};
        int pilih = JOptionPane.showOptionDialog(this, pesan, "Selesai", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, pilihan, pilihan[0]);
        dispose();
        if (pilih == 0) new StartFrame().setVisible(true);
        else System.exit(0);
    }

    private void catat(String teks) {
        log.append(teks + "\n");
        log.setCaretPosition(log.getDocument().getLength());
    }

    private static void isi(JProgressBar bar, String label, int nilai, int max) {
        bar.setMaximum(max);
        bar.setValue(nilai);
        bar.setStringPainted(true);
        bar.setString(label + " " + nilai + "/" + max);
    }

    private static JPanel panel(JComponent... isi) {
        JPanel p = new JPanel(new GridLayout(0, 1, 0, 5));
        for(JComponent c : isi) p.add(c);
        return p;
    }

    private static JButton tombol(String teks, Runnable aksi) {
        JButton b = new JButton(teks);
        b.addActionListener(e -> aksi.run());
        return b;
    }
}