public class Warrior extends Hero {

    public Warrior(String nama) {
        super(nama, 120, 30, 16);
    }

    @Override
    public int pakaiSkill(Karakter target) {
        if (!pakaiMp(15)) return -1;
        return target.terimaDamage((int) (getAttack() * 1.5));
    }

    @Override
    public String getNamaSkill() {
        return "Heavy Strike";
    }
}
