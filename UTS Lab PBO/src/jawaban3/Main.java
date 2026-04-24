package jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LotreBoard game = new LotreBoard();

        System.out.println("=====Permainan Lotre Gosok=====");

        //looping sampai game berakhir
        while (!game.isGameOver()) {
            game.displayBoard(); //menampilkan papaan

            System.out.print("Masukkan baris (0-3): ");
            int row = input.nextInt();

            System.out.print("Masukkan kolom (0-4): ");
            int col = input.nextInt();

            // Validasi input baris dan kolom
            if (row < 0 || row > 3 || col < 0 || col > 4) {
                System.out.println("Input tidak valid!");
                continue;
            }

            //cek apakah aman atau tidak (true atau false)
            boolean aman = game.guess(row, col);

            if (!aman) {
                System.out.println("DUARR! Kamu kena bom!");
                break;
            } else {
                System.out.println("Aman!");
            }
        }

        //tampilkan papan lagi
        game.displayBoard();

        //cek ini setiap loop untuk memastikan game sudah berakhir atau belum
        if (game.isWin()) {
            System.out.println("HORE! Kamu menang!");
        } else {
            System.out.println("Game Over!");
        }
    }
}