package jawaban2;

public class Kendaraan {
    //attribut Class Kendaraan
    private String jenisKendaraan;
    private int durasiJamParkir;

    //constructor - menerima parameter jenisKendaraan
    public Kendaraan(String jenisKendaraan) {
        this.jenisKendaraan = jenisKendaraan.toLowerCase();
    }

    // method Overloading untuk hitungDurasi
    //hitungDurasi dengan total jam parkir
    public void hitungDurasi(int durasiJamParkir) {
        this.durasiJamParkir = durasiJamParkir;
    }

    //hitungDurasi dengan memasukkan jam masuk dan jam keluar
    public void hitungDurasi(int masuk, int keluar) {
        if (keluar >= masuk) {
            // jika di hari yang sama
            this.durasiJamParkir = keluar - masuk;
        } else {
            // jika lewat tengah malam (masuk 8 pagi keluar 1 pagi)
            this.durasiJamParkir = (24 - masuk) + keluar;
        }
    }

    // method getTarif untuk mendapatkan tarif parkir
    private double getTarif() {
        switch (jenisKendaraan) {
            case "motor":
                return 2000; //motor tarif parkir per jam 2000
            case "mobil":
                return 5000; //mobil tarif parkir per jam 5000
            case "truk":
                return 10000; //truk tarif parkir per jam 10000
            default:
                return 0;
        }
    }

    // method hitungBiaya
    public double hitungBiaya() {
        double total = getTarif() * durasiJamParkir; //menjumlahkan total biaya dengan tarif dikali durasi jam parkir

        if (durasiJamParkir > 5) {
            total *= 0.9; //harga yang harus dibayar setelah diskon 10%, yaitu 90%
        }

        return total;
    }

    //method untuk menampilkan ringkasan atau rangkuman dari kendaraan yang kita isi
    public void tampilkanRingkasan() {
        System.out.println("_____________________________________________________________________");
        System.out.println("Jenis Kendaraan : " + jenisKendaraan);
        System.out.println("Durasi Parkir   : " + durasiJamParkir + " jam");
        System.out.println("Total Biaya     : Rp " + hitungBiaya());
        System.out.println("_____________________________________________________________________");
    }
}
