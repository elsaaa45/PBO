package Pertemuan10;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Hewan harimau, elang, gajah;

        // Input data Karnivora 1
        System.out.println("=== HEWAN KARNIVORA ===");
        System.out.print("Nama    : "); String nama1 = input.nextLine();
        System.out.print("Habitat : "); String habitat1 = input.nextLine();
        System.out.print("Umur    : ");
        int umur1 = Integer.parseInt(input.nextLine());
        System.out.print("Mangsa  : "); String mangsa1 = input.nextLine();
        harimau = new Karnivora(nama1, habitat1, umur1, mangsa1);
        
        // Input data Karnivora 2
        System.out.println();
        System.out.println("=== HEWAN KARNIVORA 2 ===");
        System.out.print("Nama    : "); String nama2 = input.nextLine();
        System.out.print("Habitat : "); String habitat2 = input.nextLine();
        System.out.print("Umur    : ");
        int umur2 = Integer.parseInt(input.nextLine());
        System.out.print("Mangsa  : "); String mangsa2 = input.nextLine();
        elang = new Karnivora(nama2, habitat2, umur2, mangsa2);

        // Input data Herbivora
        System.out.println();
        System.out.println("=== HEWAN HERBIVORA ===");
        System.out.print("Nama    : "); String nama3 = input.nextLine();
        System.out.print("Habitat : "); String habitat3 = input.nextLine();
        System.out.print("Umur    : ");
        int umur3 = Integer.parseInt(input.nextLine());
        System.out.print("Makanan : "); String makanan3 = input.nextLine();
        gajah = new Herbivora(nama3, habitat3, umur3, makanan3);

        System.out.println( );

        // Menampilkan data Hewan
        System.out.println("  INFORMASI HEWAN  ");
        System.out.println("===================");

        // Kelompok  Karnivora
        System.out.println("  Hewan Karnivora ");
        harimau.info();
        harimau.bergerak();
        harimau.makan();

        System.out.println(" ");

        System.out.println("  Hewan Karnivora  ");
        elang.info();
        elang.bergerak();
        elang.makan();

        System.out.println(" ");

        // Kelompok Herbivora
        System.out.println("  Hewan Herbivora  ");
        gajah.info();
        gajah.bergerak();
        gajah.makan();

        input.close();
    }

}