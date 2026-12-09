<<<<<<< HEAD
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
=======
public class TurunanAbstrak extends AbstrakClass {
    int x;

    public TurunanAbstrak(int a, int b, int c) {
        super(a, b, c);
        x = a + b + c;
    }
    public void printX() {
        IO.println(x);
    }
}
>>>>>>> c4441a65f4a221c7fd9837c95f4a8d9289ba0416
