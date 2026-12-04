package Pertemuan10;

public class Karnivora extends Hewan {
    private String mangsa;

    public Karnivora(String nama, String habitat, int umur, String mangsa) {
        super(nama, habitat, umur);
        this.mangsa = mangsa;
    }
    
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
        System.out.println("Nama    : " + getNama());
        System.out.println("Jenis   : Karnivora");
        System.out.println("Mangsa  : " + mangsa);
    }
}

