package jawaban2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in); // input
        // nilai awal
        String lanjut = "y";
        int totalKendaraan = 0;
        double totalSemuaBiaya = 0;

        System.out.println("======= Welcome to ParkingChan =======");
        // selama lanjut = y ulangi
        while (lanjut.equalsIgnoreCase("y")) {

            System.out.print("\nEnter vehicle type (Motor/Mobil/Truk) : ");
            String jenis = input.nextLine();

            Kendaraan k = null;

            if (jenis.equalsIgnoreCase("motor")) { // validasi
                k = new Motor();
            } else if (jenis.equalsIgnoreCase("mobil")) {
                k = new Mobil();
            } else if (jenis.equalsIgnoreCase("truk")) {
                k = new Truk();
            } else {
                System.out.println("Jenis tidak valid!");
                continue;
            }

            System.out.print("Enter Duration (Manual/Time): ");
            String metode = input.nextLine();

            double biaya = 0;

            if (metode.equalsIgnoreCase("manual")) { // validasi
                System.out.print("Enter Duration (in hour): ");
                int durasi = input.nextInt();
                k.setDurasi(durasi);
                biaya = k.hitungBiaya();

            } else if (metode.equalsIgnoreCase("time")) {
                System.out.print("Enter entry time : ");
                int masuk = input.nextInt();

                System.out.print("Enter exit time  : ");
                int keluar = input.nextInt();

                k.setDurasi(masuk, keluar);
                biaya = k.hitungBiaya();
            } else {
                System.out.println("Metode tidak valid!");
                input.nextLine();
                continue;
            }

            input.nextLine();

            // output
            System.out.println("\n---- PARKING SUMMARY ----");
            System.out.println("Vehicle Type   : " + jenis);
            System.out.println("Parking Time   : " + k.durasi + " hour(s)");
            System.out.println("Total Fee      : Rp" + biaya);

            totalKendaraan++;
            totalSemuaBiaya += biaya;

            System.out.print("\nAdd another vehicle? (y/n): ");
            lanjut = input.nextLine();
        }

        // output output final
        System.out.println("\n======= FINAL REPORT =======");
        System.out.println("Total Vehicle Final    : " + totalKendaraan);
        System.out.println("Total Parking Fees Final : " + totalSemuaBiaya);
        System.out.println("Thank You.....");

        input.close();
    }
}