package jawaban1;

import java.util.Scanner;
// scanner untuk input
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in); // untuk input
        Perusahaan perusahaan = new Perusahaan(); // perusahaan A

        int pilihan;
        // menu pilihan
        do {
            System.out.println("\n    MENU    ");
            System.out.println("1. Tambah Karyawan");
            System.out.println("2. Hapus Karyawan");
            System.out.println("3. Ubah Posisi");
            System.out.println("4. Ubah Gaji");
            System.out.println("5. Tampilkan Semua Karyawan");
            System.out.println("6. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) { // jika salah satu dipilih

                case 1: // input semua atribut karyawan
                    System.out.print("ID: ");
                    String id = input.nextLine();

                    System.out.print("Nama: ");
                    String nama = input.nextLine();

                    System.out.print("Posisi: ");
                    String posisi = input.nextLine();

                    System.out.print("Gaji: ");
                    double gaji = input.nextDouble();
                    input.nextLine();

                    System.out.print("Tanggal Bergabung: ");
                    String tanggal = input.nextLine();

                    Karyawan k = new Karyawan(id, nama, posisi, gaji, tanggal);
                    perusahaan.tambahKaryawan(k);
                    break;

                case 2: // hapus karyawan berdasarkan ID
                    System.out.print("Masukkan ID: ");
                    String idHapus = input.nextLine();
                    perusahaan.hapusKaryawan(idHapus);
                    break;

                case 3: // ganti posisi
                    System.out.print("Masukkan ID: ");
                    String idPosisi = input.nextLine();

                    System.out.print("Posisi baru: ");
                    String posisiBaru = input.nextLine();

                    perusahaan.ubahPosisi(idPosisi, posisiBaru);
                    break;

                case 4: // ganti gaji
                    System.out.print("Masukkan ID: ");
                    String idGaji = input.nextLine();

                    System.out.print("Gaji baru: ");
                    double gajiBaru = input.nextDouble();
                    input.nextLine();

                    perusahaan.ubahGaji(idGaji, gajiBaru);
                    break;

                case 5: // tampilkan semua
                    perusahaan.tampilSemua();
                    break;

                case 6: // keluar dari program
                    System.out.println("Program selesai.");
                    break;

                default: // jika pilihan tak sesuai dengan yang disediakan
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 6); // selama pilihan bukan 6 ulangi

        input.close();
    }
}