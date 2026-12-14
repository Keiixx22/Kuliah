public class BossMonster extends Monster implements SkillKhusus {
    public BossMonster(String nama, int maxHp, int attack) {
        super(nama, maxHp, attack);
    }
    @Override
    public int pakaiSkill(Karakter target) {
        return target.terimaDamage((int) (getAttack() * 1.5));
    }

    @Override
    public String getNamaSkill() {return "Dragon Breath";}
}