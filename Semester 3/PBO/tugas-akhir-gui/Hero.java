public abstract class Hero extends Karakter implements SkillKhusus {
    private int mp;
    private final int maxMp;
    private int jumlahPotion = 3;
    private boolean bertahan;

    protected Hero(String nama, int maxHp, int maxMp, int attack) {
        super(nama, maxHp, attack);
        this.maxMp = maxMp;
        this.mp = maxMp;
    }

    @Override
    public int serang(Karakter target) {
        return target.terimaDamage(getAttack());
    }

    public void bertahan() {
        bertahan = true;
        pulihkanMp(10);
    }

    @Override
    public int terimaDamage(int damage) {
        if(bertahan) damage /= 2;
        bertahan = false;
        return super.terimaDamage(damage);
    }

    protected boolean pakaiMp(int cost) {
        if (mp < cost) return false;
        mp -= cost;
        return true;
    }

    public void pulihkanMp(int jumlah) {
        mp = Math.min(maxMp, mp + Math.max(0, jumlah));
    }

    public boolean minumPotion() {
        if (jumlahPotion == 0) return false;
        jumlahPotion--;
        heal(35);
        return true;
    }

    public int getMp() {return mp;}
    public int getMaxMp() {return maxMp;}
    public int getJumlahPotion() {return jumlahPotion;}
}