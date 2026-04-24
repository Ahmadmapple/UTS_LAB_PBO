package jawaban1;

public class Karyawan {
    //attribut kelas
    private String id;
    private String nama;
    private String posisi;
    private int gaji;

    //constructor kelas - id tidak diberi setId biar nilai id tidak bisa diganti
    public Karyawan (String id, String nama, String posisi, int gaji){
        this.id = id;
        this.setNama(nama);
        this.setPosisi(posisi);
        this.setGaji(gaji);
    }
    //getter dan setter
    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getPosisi() {
        return posisi;
    }

    public void setPosisi(String posisi) {
        this.posisi = posisi;
    }

    public int getGaji() {
        return gaji;
    }

    //setGaji memvalidasi dulu nilai gaji agar tidak negatif
    public void setGaji(int gaji) {
        if (gaji >= 0) {
            this.gaji = gaji;
        } else {
            System.out.println("Gaji tidak boleh bernilai negatif");
            this.gaji = 0;
            }
        }
    }
