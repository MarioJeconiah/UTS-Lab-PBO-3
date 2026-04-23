package jawaban1;

import java.util.ArrayList;
// untuk variabel daftar karyawan

public class Perusahaan {
    private ArrayList<Karyawan> daftarKaryawan;
    // Array untuk daftar karyawan

    // Constructor
    public Perusahaan() {
        daftarKaryawan = new ArrayList<>();
    }

    // Tambah karyawan
    public void tambahKaryawan(Karyawan k) {
        if (cariKaryawan(k.getId()) != null) { // Validasi
            System.out.println("ID sudah ada.");
        } else {
            daftarKaryawan.add(k);
            System.out.println("Karyawan berhasil ditambah");
        }
    }

    // Hapus karyawan
    public void hapusKaryawan(String id) {
        Karyawan k = cariKaryawan(id);

        if (k != null) { // validasi
            daftarKaryawan.remove(k);
            System.out.println("Karyawan berhasil dihapus.");
        } else {
            System.out.println("ID tidak ditemukan.");
        }
    }

    // Ubah posisi karyawan
    public void ubahPosisi(String id, String posisiBaru) {
        Karyawan k = cariKaryawan(id);
        if (k != null) {
            k.setPosisi(posisiBaru);
            System.out.println("Posisi berhasil diubah.");
        } else {
            System.out.println("ID tidak ditemukan.");
        }
    }

    // Ubah gaji
    public void ubahGaji(String id, double gajiBaru) {
        Karyawan k = cariKaryawan(id);
        if (k != null) {
            k.setGaji(gajiBaru);
        } else {
            System.out.println("ID tidak ditemukan.");
        }
    }

    // Cari berdasarkan ID
    public Karyawan cariKaryawan(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) {
                return k;
            }
        }
        return null;
    }

    // Tampilkan semua
    public void tampilSemua() {
        if (daftarKaryawan.isEmpty()) { // validasi
            System.out.println("Karyawan kosong.");
        } else {
            for (Karyawan k : daftarKaryawan) {
                k.tampilkan();
            }
        }
    }

    // Total gaji
    public double totalGaji() {
        double total = 0;
        for (Karyawan k : daftarKaryawan) {
            total += k.getGaji();
        }
        return total;
    }
}