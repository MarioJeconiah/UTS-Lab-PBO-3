package jawaban1;

public class Karyawan {
    private String id;
    private String nama;
    private String posisi;
    private double gaji;
    private String tanggalBergabung; // atribut baru

    // Constructor
    public Karyawan(String id, String nama, String posisi, double gaji, String tanggalBergabung) {
        this.id = id;
        this.nama = nama;
        this.posisi = posisi;
        this.tanggalBergabung = tanggalBergabung;
        setGaji(gaji);
    }

    // Getter
    public String getId() {
        return id;
    }
    // Getter
    public String getNama() {
        return nama;
    }
    // Getter
    public String getPosisi() {
        return posisi;
    }
    // Getter
    public double getGaji() {
        return gaji;
    }
    // Getter
    public String getTanggalBergabung() {
        return tanggalBergabung;
    }

    // Setter
    public void setPosisi(String posisi) {
        this.posisi = posisi;
    }
    // Setter
    public void setGaji(double gaji) {
        if (gaji < 0) { // validasi
            System.out.println("Gaji tidak boleh negatif");
        } else {
            this.gaji = gaji;
        }
    }
    // Setter
    public void setTanggalBergabung(String tanggalBergabung) {
        this.tanggalBergabung = tanggalBergabung;
    }

    // Menampilkan data karyawan
    public void tampilkan() {
        System.out.println("\nID: " + getId() + ", Nama: " + getNama() + "\nPosisi: " + getPosisi() + "\nGaji: " + getGaji() + "\nTanggal Bergabung: " + getTanggalBergabung());
    }
}
