package jawaban1;

import java.util.ArrayList;

public class Perusahaan {
    //kelas Karyawan disimpan dalam array list
    private ArrayList<Karyawan> daftarKaryawan;

    //constructor menginisialisasi array list
    public Perusahaan(){
        daftarKaryawan = new ArrayList<>();
    }

    public void addKaryawan(Karyawan karyawan) {
        // id dicari dengan looping
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(karyawan.getId())) {
                System.out.println("Proses Gagal! ID Karyawan sudah digunakan.");
                return; // Langsung keluar dari method jika id dapat
            }
        }

        // Baris ini hanya akan jalan kalau looping di atas selesai (ID tidak ditemukan)
        daftarKaryawan.add(karyawan);
        System.out.println("Karyawan baru berhasil ditambahkan.");
    }

    //method removeKaryawan untuk menghapus data karyawan sesuai id
    public void removeKaryawan(String id){
        for (Karyawan k : daftarKaryawan) { //mencari id karyawan dari setiap karyawan
            if (k.getId().equals(id)) {
                daftarKaryawan.remove(k); //kalo dapat id yang sama maka hapus
                System.out.println("Karyawan berhasil dihapus.");
                return;
            }
        }
        System.out.println("Proses Gagal! ID Karyawan tidak ditemukan."); //kalo gagal maka gagal hapus
    }

    //method updatePosisi untuk mengubah posisi karyawan
    public void updatePosisi(String id, String posisiBaru) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) {
                k.setPosisi(posisiBaru); //sama seperti method removeKaryawan, bedanya ini mengubah nilai posisi
                System.out.println("Posisi berhasil diubah.");
                return;
            }
        }
        System.out.println("Gagal! ID tidak ditemukan.");
    }

    //method updateGaji untuk mengubah data gaji
    public void updateGaji(String id, int gajiBaru) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) {
                if (gajiBaru >= 0) { //gaji divalidasi agar bernilai lebih besar atau sama dengan 0
                    k.setGaji(gajiBaru); //jika id dapat maka ubah gaji
                    System.out.println("Gaji berhasil diupdate.");
                } else {
                    System.out.println("Gaji tidak boleh negatif!");
                }
                return;
            }
        }
        System.out.println("Gagal! ID tidak ditemukan.");
    }

    //method cariKaryawan untuk mencari data karyawan tertentu dengan id
    public void cariKaryawan(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) {//kalau dapat id yang sama maka tampilkan data karyawan yang dicari
                System.out.println("_____________________________________________________________________");
                System.out.println("Data Karyawan:");
                System.out.println(k.getId() + " | " + k.getNama() + " | " + k.getPosisi() + " | " + k.getGaji());
                System.out.println("_____________________________________________________________________");
                return;
            }
        }
        System.out.println("Karyawan tidak ditemukan.");
    }

    //method tampilSemua untuk menampilkan seluruh data karyawan yang sudah di input
    public void tampilSemua() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Belum ada data karyawan.");
            return;
        }
        System.out.println("_____________________________________________________________________");
        for (Karyawan k : daftarKaryawan) {
            System.out.println(k.getId() + " | " + k.getNama() + " | " + k.getPosisi() + " | " + k.getGaji());
        }
        System.out.println("_____________________________________________________________________");
    }

}
