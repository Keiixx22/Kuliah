abstract class AbstrakClass {
    int a, b, c;
    public AbstrakClass(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    public int kali() {
        return a*b*c;
    }
    void main() {
        AbstrakClass ac = new AbstrakClass(2,3,4);
    }
}
