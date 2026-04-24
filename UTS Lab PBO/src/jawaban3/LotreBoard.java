package jawaban3;

import java.util.Random;

public class LotreBoard {
    // attribut Class LotreBoard
    private char[][] board;
    private boolean[][] revealed;
    private int[][] data;

    //constructor LotreBoard membuat papan baru
    public LotreBoard() {
        board = new char[4][5];
        revealed = new boolean[4][5];
        data = new int[4][5];
        generateBoard(); //method untuk memasang bom di papan
    }

    // method generateBoard akan mengenerate 2 bom dengan posisi random di papan
    public void generateBoard() {
        Random rand = new Random(); //menghasilkan angka random
        int bom = 0; //counter atau variable penghitung untuk memastikan bom tepat berjumlah 2

        while (bom < 2) {
            int r = rand.nextInt(4); //r menyimpan nilai acak 0 - 3
            int c = rand.nextInt(5); //c menyimpan nilai acak 0 - 4

            if (data[r][c] == 0) { //mengecek apakah nilai asli nya 0 atau tidak
                data[r][c] = 1; // kalo 0 maka diubah jadi 1 (ada bom nya disitu dan untuk menghindari 2 bom di satu tempat yang sama)
                bom++;
            }
        }
    }

    // method displayBoard untuk menampilkan papan
    public void displayBoard() {
        System.out.println("\n=== LOTRE ===");

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (!revealed[i][j]) {
                    System.out.print("* ");
                } else {
                    System.out.print(board[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    // Method guess cek apakah kotak sudah pernah dibuka sebelumnya
    public boolean guess(int row, int col) {
        if (revealed[row][col]) {
            System.out.println("Kotak sudah dibuka!");
            return true;
        }

        // ditandai bahwa kotak ini sekarang sudah dibuka
        revealed[row][col] = true;

        //cek apakah bom atau bukan
        if (data[row][col] == 1) {
            board[row][col] = 'X'; // ada bom
            return false;
        } else {
            board[row][col] = 'O'; // kotak aman
            return true;
        }
    }

    public boolean isGameOver() {
        int safeOpened = 0; //total kotak aman yang terbuka
        boolean kenaBom = false; //status sudah kena bom atau belum

        //loop semua kotak di papan
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {

                //jika kotak yang dibuka isinya adalah bom
                if (revealed[i][j] && data[i][j] == 1) {
                    kenaBom = true; //status berubah
                }

                //jika kotak yang dibuka isinya aman
                if (revealed[i][j] && data[i][j] == 0) {
                    safeOpened++; //total kotak aman yg dibuka bertambah
                }
            }
        }

        return kenaBom || safeOpened == 18; //return salah satu hasil dari dua variabel tersebut
    }

    // Cek apakah menang
    public boolean isWin() {
        int safeOpened = 0;

        //loop semua papan aman yang kebuka
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (revealed[i][j] && data[i][j] == 0) {
                    safeOpened++;
                }
            }
        }

        //menang jika safeOpened = 18
        return safeOpened == 18;
    }
}