interface ActivityLampu {
    public static final int lampuHidup = 1;
    public static final int lampuMati = 0;
    public static final int lampuRedup = 2; //Tugas
    public abstract void matikanLampu();
    public abstract void hidupkanLampu();
    public abstract void redupkanLampu(); // Tugas
}

public class Lampu implements ActivityLampu {
    public int statusLampu;

    @Override
    public void matikanLampu() {
        if (statusLampu == 0) {
            IO.println("Lampu sudah dalam kondisi mati");
        } else if (statusLampu == 1) {
            statusLampu = -1;
            IO.println("Lampu sudah dimatikan");
        }
    }

    @Override
    public void hidupkanLampu() {
        if (statusLampu == 1) {
            IO.println("Lampu sudah dinyalakan\n***");
        } else {
            statusLampu += 1;
            IO.println("Lamu sudah dalam kondisi menyala");
        }
    }


    // TUGAS BANGGG
    @Override
    public void redupkanLampu() {
        if (statusLampu == lampuRedup) {
            IO.println("Lampu sudah dalam kondisi redup");
        } else {
            statusLampu = lampuRedup;
            IO.println("Lampu sudah diredupkan");
        }
    }

    public int setSaklar(int saklar) {
        statusLampu = saklar;
        return statusLampu;
    }
}