package Pertemuan10;

public class Hewan {
    protected String nama;
    private String habitat;
    private int umur;

    // PROTECTED: diisi oleh subclass (Karnivora / Herbivora)
    protected String jenisMakanan;

    public Hewan(String nama, String habitat, int umur) {
        this.nama = nama;
        this.habitat = habitat;
        this.umur = umur;
        this.jenisMakanan = "Belum diketahui";
    }

    // Getter public untuk atribut private
    public int getUmur() {
        return umur;
    }

    // Metode PROTECTED: Hanya bisa dipanggil oleh Hewan dan Subclass-nya
    protected String getHabitat() {
        return habitat;
    }

    // Metode PROTECTED: Hanya boleh dipicu oleh kelas internal atau turunan
    protected void catatLogGerak(String jenisGerakan) {
        System.out.println(nama + " melakukan aktivitas " + jenisGerakan + " di " + habitat);
    }

    // Metode PROTECTED: mencatat aktivitas makan (dipakai oleh turunan)
    protected void catatLogMakan(String makanan) {
        System.out.println( nama + " sedang makan " + makanan + " di " + habitat);
    }

    // Metode PUBLIC yang akan di-override (Polymorphism)
    public void bergerak() {
        catatLogGerak("bergerak");
    }

    public void makan() {
        catatLogMakan("makanan umum");
    }

   public void info() {
        System.out.println("Nama    : " + nama);
        System.out.println("Habitat : " + habitat);
        System.out.println("Umur    : " + umur + " tahun");
    }
}