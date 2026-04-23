package jawaban2;

public class Truk extends Kendaraan {

    @Override
    public double hitungBiaya() {
        double total = durasi * 8000;

        if (durasi > 5) { // validasi
            total *= 0.9;
        }

        return total;
    }
}