package jawaban2;

public class Motor extends Kendaraan {

    @Override
    public double hitungBiaya() {
        double total = durasi * 2000;

        if (durasi > 5) { // validasi
            total *= 0.9;
        }

        return total;
    }
}