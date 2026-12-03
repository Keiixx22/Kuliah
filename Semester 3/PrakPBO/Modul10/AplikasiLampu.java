import java.util.Scanner;

public class AplikasiLampu {
    void main() {
        Lampu lampu = new Lampu();
        Scanner sc = new Scanner(System.in);

        lampu.setSaklar(0);
       IO.println("Status Lampu = " + lampu.statusLampu);
       IO.println("Ketikkan:");
       IO.println("0 untuk mematikan lampu");
       IO.println("1 untuk menyalakan lampu");
       IO.println("2 untuk meredupkan lampu"); //Tugas

        int pilihan = sc.nextInt();
        lampu.setSaklar(pilihan);

        if (pilihan == 0) {
            lampu.matikanLampu();
        } else if (pilihan == 1) {
            lampu.hidupkanLampu();
        } else if (pilihan == 2) {
            lampu.redupkanLampu();
        } else {
           IO.println("Pilihan tidak valid");
        }

        sc.close();
    }
}