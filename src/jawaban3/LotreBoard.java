package jawaban3;

import java.util.Random;

public class LotreBoard {
    boolean[][] revealed = new boolean[4][5];
    int[][] data = new int[4][5]; // 0 aman, 1 bom

    boolean gameOver = false;
    int openedSafe = 0;

    // generate board
    public void generateBoard() {
        Random rand = new Random();

        // isi awal
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                data[i][j] = 0;
                revealed[i][j] = false;
            }
        }

        // pasang 2 bom random
        int bom = 0;
        while (bom < 2) {
            int r = rand.nextInt(4);
            int c = rand.nextInt(5);

            if (data[r][c] == 0) {
                data[r][c] = 1;
                bom++;
            }
        }
    }

    // tampil papan
    public void displayBoard() {
        System.out.println("Kotak Aman");

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {

                if (!revealed[i][j]) {
                    System.out.print("* ");
                } else {
                    if (data[i][j] == 0) {
                        System.out.print("O ");
                    } else {
                        System.out.print("X ");
                    }
                }
            }
            System.out.println();
        }
    }

    // proses tebakan
    public boolean guess(int row, int col) {

        if (revealed[row][col]) {
            System.out.println("Kotak telah dibuka sebelumnya!");
            return true;
        }

        revealed[row][col] = true;

        if (data[row][col] == 1) {
            System.out.println("BOOM! Anda menemukan bom! Permainan berakhir.");
            gameOver = true;
            return false;
        } else {
            openedSafe++;
            System.out.println("Kotak Aman");
            return true;
        }
    }

    // cek game over
    public boolean isGameOver() {
        if (gameOver) return true;

        if (openedSafe == 18) {
            System.out.println("Selamat! Anda membuka semua kotak aman!");
            return true;
        }

        return false;
    }
}