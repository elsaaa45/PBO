package Pertemuan10;

public class Hewan {
    protected String nama;
    private String habitat;
    private int umur;
    protected String jenisMakanan;

    public Hewan(String nama, String habitat, int umur) {
        this.nama = nama;
        this.habitat = habitat;
        this.umur = umur;
    }

    // Getter public untuk atribut private
    public String getNama() {
        return nama;
    }
    public int getUmur() {
        return umur;
    }

    // Metode Protected
    protected String getHabitat() {
        return habitat;
    }

    protected void catatLogGerak(String jenisGerakan) {
        System.out.println(nama + " melakukan aktivitas" + jenisGerakan + habitat);
    }

    // Metode yang akan di-override (Polymorphism)
    public void makan() {
        System.out.println(nama + " sedang makan.");
    }

    public void bergerak() {
        catatLogGerak(" di ");
    }

   public void info() {
        System.out.println("Nama    : " + nama);
        System.out.println("Habitat : " + habitat);
        System.out.println("Umur    : " + umur + " tahun");
   }
}