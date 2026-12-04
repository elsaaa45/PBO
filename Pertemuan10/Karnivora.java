package Pertemuan10;

public class Karnivora extends Hewan {

    // PRIVATE: hanya bisa diakses di dalam class Karnivora
    private String mangsa;

    public Karnivora(String nama, String habitat, int umur, String mangsa) {
        super(nama, habitat, umur);
        this.mangsa = mangsa;
    }

    // PRIVATE: hanya dipakai di dalam class Karnivora
    // (habitat milik induk diambil lewat getter protected)
    private String areaBerburu() {
        return getHabitat();
    }

    @Override
    public void makan() {
        System.out.println(nama + " memakan " + mangsa);
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Jenis   : Karnivora");
        System.out.println("Mangsa  : " + mangsa);
    }
}