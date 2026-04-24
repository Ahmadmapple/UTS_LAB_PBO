package jawaban2;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //instaniasi scanner dan list
        Scanner input = new Scanner(System.in);
        ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();

        String lanjut = "";//variable yang menerima pilihan user (y/n)

        do {
            System.out.println("____________________________PARKING CHAN_____________________________");

            //input jenis kendaraan
            System.out.print("Jenis kendaraan (motor/mobil/truk): ");
            String jenis = input.nextLine();

            // Validasi jenis kendaraan
            if (!jenis.equalsIgnoreCase("motor") &&
                    !jenis.equalsIgnoreCase("mobil") &&
                    !jenis.equalsIgnoreCase("truk")) {

                System.out.println("Jenis kendaraan tidak valid!");
                continue;//lanjut looping
            }

            Kendaraan k = new Kendaraan(jenis); //buat class Kendaraan baru dengan jenis yang tadi di input

            System.out.println("Pilih metode input durasi:");
            System.out.println("1. Input langsung durasi");
            System.out.println("2. Input jam masuk & keluar");
            System.out.print("Pilihan: ");
            int pilihan = input.nextInt(); //variabel untuk memilih pilihan input durasi

            if (pilihan == 1) {
                System.out.print("Masukkan durasi (jam): ");
                int durasi = input.nextInt();

                if (durasi <= 0) {//durasi jam tidak boleh kurang dari 0
                    System.out.println("Durasi harus lebih dari 0!");
                    input.nextLine();
                    continue; //lanjut looping
                }

                k.hitungDurasi(durasi);//durasi jam parkir di hitung ke Class Kendaraan

            } else if (pilihan == 2) {
                System.out.print("Jam masuk (0-23): ");
                int masuk = input.nextInt(); //input jam masuk

                System.out.print("Jam keluar (0-23): ");
                int keluar = input.nextInt(); //input jam keluar

                // Validasi jam agar diantara 0 - 23
                if (masuk < 0 || masuk > 23 || keluar < 0 || keluar > 23) {
                    System.out.println("Jam harus antara 0 - 23!");
                    input.nextLine();
                    continue;
                }

                // durasi jam parkir di hitung ke Class Kendaraan
                k.hitungDurasi(masuk, keluar);

            } else {
                System.out.println("Pilihan tidak valid!");
                input.nextLine();
                continue;
            }

            input.nextLine(); // untuk membersihkan buffer dari sisa inputan user

            // data kendaraan disimpan ke daftarKendaraan
            daftarKendaraan.add(k);

            // Tampilkan ringkasan kendaraan tersebut langsung
            k.tampilkanRingkasan();

            System.out.print("Tambah kendaraan lagi? (y/n): ");
            lanjut = input.nextLine();

        } while (lanjut.equalsIgnoreCase("y"));//membandingkan inputan apakah y atau n tanpa membandingkan apakah inputannya kapital atau tidak

        System.out.println("_________________________RINGKASAN AKHIR___________________________");

        int totalKendaraan = daftarKendaraan.size();//untuk mendapatkan jumlah kendaraan yang dihitung
        double totalBiaya = 0;

        for (Kendaraan k : daftarKendaraan) {
            totalBiaya += k.hitungBiaya(); //menjumlahkan total biaya parkir dari semua kendaraan
        }

        //total kendaraan dan biaya parkir di outputkan
        System.out.println("Total Kendaraan : " + totalKendaraan);
        System.out.println("Total Biaya     : Rp " + totalBiaya);
    }
}