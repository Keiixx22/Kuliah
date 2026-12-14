public class Mage extends Hero {
    public Mage(String nama) {super(nama, 85,80,20);}

    @Override
    public int pakaiSkill(Karakter target) {
        if (!pakaiMp(20)) return -1;
        return target.terimaDamage(getAttack());
    }

    @Override
    public String getNamaSkill() { return "Fireball"; }
}