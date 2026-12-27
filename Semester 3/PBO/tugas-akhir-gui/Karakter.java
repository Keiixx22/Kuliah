public abstract class Karakter {

    private final String nama;
    private int hp;
    private final int maxHp, attack;

    protected Karakter(String nama, int maxHp, int attack) {
        this.nama = nama;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.attack = attack;
    }

    public abstract int serang(Karakter target);

    public int terimaDamage(int damage) {
        int kena = Math.max(0, damage);
        hp = Math.max(0, hp - kena);
        return kena;
    }

    public void heal(int jumlah) {
        hp = Math.min(maxHp, hp + Math.max(0, jumlah));
    }

    public boolean masihHidup() {
        return hp > 0;
    }

    public String getNama() {
        return nama;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getAttack() {
        return attack;
    }
}
