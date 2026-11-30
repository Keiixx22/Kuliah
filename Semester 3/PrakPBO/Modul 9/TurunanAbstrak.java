public class TurunanAbstrak extends AbstrakClass {
    int x;

    public TurunanAbstrak(int a, int b, int c, int x) {
        super(a, b, c);
        x = a + b + c;
    }
    public void printX() {
        IO.println(x);
    }
    void main() {
        TurunanAbstrak tac = new TurunanAbstrak(2,3,4);
        tac.printX();
        IO.println(tac.kali());
    }
}
