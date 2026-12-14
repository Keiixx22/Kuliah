public class Assassin extends Hero {
    public Assassin(String nama) {
        super(nama, 100, 50, 18);
    }

    private int tebas() {
        return Math.random() < 0.3 ? (int) (getAttack() * 1.5) : getAttack();
    }
    
    @Override
    public int pakaiSkill(Karakter target) {
        if (!pakaiMp(15)) return -1;
        return target.terimaDamage(tebas()) + target.terimaDamage(tebas());
    }

    @Override
    public String getNamaSkill() {return "Double Slash";}
}