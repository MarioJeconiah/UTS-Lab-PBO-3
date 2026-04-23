package jawaban2;

public class Kendaraan {
    protected int durasi;

    // setter
    public void setDurasi(int durasi) {
        this.durasi = durasi;
    }

    // setter
    public void setDurasi(int masuk, int keluar) {
        this.durasi = keluar - masuk;
    }

    // Method akan dioverride
    public double hitungBiaya() {
        return 0;
    }
    // tampilkan info
    public void tampil(double biaya, String jenis) {
        System.out.println("Jenis Kendaraan : " + jenis);
        System.out.println("Durasi Parkir   : " + durasi + " jam");
        System.out.println("Total Biaya     : " + biaya);
        System.out.println("-----------------------------");
    }
}