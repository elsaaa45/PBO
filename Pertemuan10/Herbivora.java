package Pertemuan10;

public class Herbivora extends Hewan {

    // PRIVATE: hanya bisa diakses di dalam class Herbivora
    private String tumbuhan;

    public Herbivora(String nama, String habitat, int umur, String tumbuhan) {
        super(nama, habitat, umur);
        this.tumbuhan = tumbuhan;
    }

    // PRIVATE: hanya dipakai di dalam class Herbivora
    // (habitat milik induk diambil lewat getter protected)
    private String areaMerumput() {
        return getHabitat();
    }

    @Override
    public void makan() {
        System.out.println(nama + " memakan " + tumbuhan);
    }

   @Override
    public void info() {
        super.info();
        System.out.println("Jenis   : Herbivora");
        System.out.println("Makanan : " + tumbuhan);
    }
}