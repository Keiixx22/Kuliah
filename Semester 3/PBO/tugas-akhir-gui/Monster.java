public class Monster extends Karakter {
    public Monster(String nama, int maxHp, int attack) {
        super(nama, maxHp, attack);
    }

    @Override
    public int serang(Karakter target) {
        return target.terimaDamage(getAttack());
    }
}