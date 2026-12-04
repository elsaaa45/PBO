package soal_mudah;
import java.util.Scanner;

public class databuku {
    String judul;
    String penulis;
    String tahunTerbit;

    public databuku(String judul, String penulis, String tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    public void tampilkanInfo() {
        System.out.println("\n==== DATA BUKU ====");
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Tahun Terbit: " + tahunTerbit);
    }

    public static void main(String[] args) {
        databuku buku1 = new databuku("Pemogram Java", "Andri", "2024");
        databuku buku2 = new databuku("Dasar Pemograman", "Budi", "2023");

        buku1.tampilkanInfo();
        buku2.tampilkanInfo();
    }
}
