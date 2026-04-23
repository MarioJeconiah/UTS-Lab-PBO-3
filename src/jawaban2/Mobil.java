package jawaban2;

public class Mobil extends Kendaraan {

    @Override
    public double hitungBiaya() {
        double total = durasi * 5000;

        if (durasi > 5) { // validasi
            total *= 0.9;
        }

        return total;
    }
}