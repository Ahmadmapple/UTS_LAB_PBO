package jawaban1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //instaniasi Scanner dan Perusahaan
        Scanner input = new Scanner(System.in);
        Perusahaan perusahaan = new Perusahaan();

        int pilihan;
        //menggunakan do while, do tampilkan menu while pilihan bukan 0
        do {
            System.out.println("\n=== SISTEM MANAJEMEN KARYAWAN ===");
            System.out.println("1. Tambah Karyawan");
            System.out.println("2. Hapus Karyawan");
            System.out.println("3. Update Posisi");
            System.out.println("4. Update Gaji");
            System.out.println("5. Tampilkan Semua Karyawan");
            System.out.println("6. Cari Karyawan");
            System.out.println("0. Keluar");

            //blok while berjalan jika nilai true
            while (true) {
                try {
                    System.out.print("Pilih menu: ");
                    pilihan = Integer.parseInt(input.nextLine()); //memastikan yang diinput angka
                    break;
                } catch (Exception e) { //kalo gk angka maka error
                    System.out.println("Input harus angka!");
                }
            }

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan ID: ");
                    String id = input.nextLine();

                    System.out.print("Masukkan Nama: ");
                    String nama = input.nextLine();

                    System.out.print("Masukkan Posisi: ");
                    String posisi = input.nextLine();

                    int gaji;
                    while (true) {
                        try {
                            System.out.print("Masukkan Gaji: ");
                            gaji = Integer.parseInt(input.nextLine());//input gaji harus angka

                            if (gaji < 0) {
                                System.out.println("Gaji tidak boleh negatif!");
                                continue;//lanjut looping
                            }

                            break;
                        } catch (Exception e) {
                            System.out.println("Input harus angka!"); //error kalo gaji bukan angka
                        }
                    }

                    Karyawan k = new Karyawan(id, nama, posisi, gaji);//semua data yang diinput ditambah ke Class Karyawan
                    perusahaan.addKaryawan(k);
                    break;

                case 2:
                    System.out.print("Masukkan ID yang ingin dihapus: ");
                    String idHapus = input.nextLine(); //input id karyawan yang ingin dihapus
                    perusahaan.removeKaryawan(idHapus);
                    break;

                case 3:
                    System.out.print("Masukkan ID: ");
                    String idPosisi = input.nextLine();

                    System.out.print("Masukkan Posisi Baru: ");
                    String posisiBaru = input.nextLine();

                    perusahaan.updatePosisi(idPosisi, posisiBaru);
                    break;

                case 4:
                    System.out.print("Masukkan ID: ");
                    String idGaji = input.nextLine();

                    int gajiBaru;
                    while (true) {
                        try {
                            System.out.print("Masukkan Gaji Baru: ");
                            gajiBaru = Integer.parseInt(input.nextLine()); //memastikan gaji baru adalah angka

                            if (gajiBaru < 0) {//dan memastikan gaji tidak negatif
                                System.out.println("Gaji tidak boleh negatif!");
                                continue;
                            }

                            break;
                        } catch (Exception e) {//error kalo gaji bukan angka
                            System.out.println("Input harus angka!");
                        }
                    }

                    perusahaan.updateGaji(idGaji, gajiBaru);
                    break;

                case 5:
                    perusahaan.tampilSemua();
                    break;

                case 6:
                    System.out.print("Masukkan ID yang dicari: ");
                    String idCari = input.nextLine();
                    perusahaan.cariKaryawan(idCari);
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 0);//kalo bukan 0 maka akan bernilai true kalo 0 maka false dan program berhenti

        input.close(); //untuk menutup scanner
    }
}