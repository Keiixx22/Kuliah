import java.util.Scanner;

interface Relation {
    boolean isGreater(Object a, Object b);
    boolean isLess(Object a, Object b);
    boolean isEqual(Object a, Object b);
}

class Line implements Relation {
    // Titik awal = (x1, x2), titik akhir = (x3, x4)
    double x1, x2, x3, x4;

    Line() {
        x1 = 0;
        x2 = 0;
        x3 = 0;
        x4 = 0;
    }

    double getLength() {
        double dx = x3 - x1;
        double dy = x4 - x2;
        return akar(dx * dx + dy * dy);
    }

    double akar(double n) {
        double hasil;
        int i;

        if (n == 0) {
            return 0;
        }

        hasil = n;
        if (hasil < 1) {
            hasil = 1;
        }

        for (i = 0; i < 100; i++) {
            hasil = (hasil + (n / hasil)) / 2;
        }

        return hasil;
    }

    @Override
    public boolean isGreater(Object a, Object b) {
        Line garisA = (Line) a;
        Line garisB = (Line) b;

        double panjangA = garisA.getLength();
        double panjangB = garisB.getLength();

        if (panjangA > panjangB) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean isLess(Object a, Object b) {
        Line garisA = (Line) a;
        Line garisB = (Line) b;

        double panjangA = garisA.getLength();
        double panjangB = garisB.getLength();

        if (panjangA < panjangB) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean isEqual(Object a, Object b) {
        Line garisA = (Line) a;
        Line garisB = (Line) b;

        double panjangA = garisA.getLength();
        double panjangB = garisB.getLength();

        if (panjangA == panjangB) {
            return true;
        } else {
            return false;
        }
    }
}

public class Main {
    static Line inputLine(Scanner input, String nama) {
        Line line = new Line();

        IO.println("Masukkan koordinat " + nama);
        IO.print("x1 (x titik awal)  : ");
        line.x1 = input.nextDouble();
        IO.print("x2 (y titik awal)  : ");
        line.x2 = input.nextDouble();
        IO.print("x3 (x titik akhir) : ");
        line.x3 = input.nextDouble();
        IO.print("x4 (y titik akhir) : ");
        line.x4 = input.nextDouble();

        return line;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Line a = inputLine(input, "Garis A");
        Line b = inputLine(input, "Garis B");

        IO.println("");
        IO.println("Panjang Garis A : " + a.getLength());
        IO.println("Panjang Garis B : " + b.getLength());

        IO.println("A lebih panjang dari B?  " + a.isGreater(a, b));
        IO.println("A lebih pendek dari B?   " + a.isLess(a, b));
        IO.println("A sama panjang dengan B? " + a.isEqual(a, b));

        input.close();
    }
}