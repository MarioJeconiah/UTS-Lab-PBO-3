package jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        LotreBoard board = new LotreBoard();
        board.generateBoard();

        System.out.println("Welcome to E-Lottery Gosok");

        while (!board.isGameOver()) {

            board.displayBoard();

            System.out.print("\nMasukkan tebakan anda (baris dan kolom): ");
            int row = input.nextInt();
            int col = input.nextInt();

            // validasi input
            if (row < 0 || row >= 4 || col < 0 || col >= 5) {
                System.out.println("Input di luar batas!");
                continue;
            }

            board.guess(row, col);
        }

        // tampil semua di akhir
        System.out.println("\nPapan akhir:");
        board.displayBoard();

        input.close();
    }
}