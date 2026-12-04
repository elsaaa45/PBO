package Pertemuan10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data Karnivora 1
        System.out.println("=== Input Karnivora 1 ===");
        System.out.print("Nama    : ");
        String nama1 = input.nextLine();
        System.out.print("Habitat : ");
        String habitat1 = input.nextLine();
        System.out.print("Umur    : ");
        int umur1 = Integer.parseInt(input.nextLine());
        System.out.print("Mangsa  : ");
        String mangsa1 = input.nextLine();

        // Input data Karnivora 2
        System.out.println();
        System.out.println("=== Input Karnivora 2 ===");
        System.out.print("Nama    : ");
        String nama2 = input.nextLine();
        System.out.print("Habitat : ");
        String habitat2 = input.nextLine();
        System.out.print("Umur    : ");
        int umur2 = Integer.parseInt(input.nextLine());
        System.out.print("Mangsa  : ");
        String mangsa2 = input.nextLine();

        // Input data Herbivora
        System.out.println();
        System.out.println("=== Input Herbivora ===");
        System.out.print("Nama    : ");
        String nama3 = input.nextLine();
        System.out.print("Habitat : ");
        String habitat3 = input.nextLine();
        System.out.print("Umur    : ");
        int umur3 = Integer.parseInt(input.nextLine());
        System.out.print("Makanan : ");
        String makanan3 = input.nextLine();

        // membuat objek masing-masing hewan (polimorfis : tipe super, isi subkelas)
        Hewan harimau = new Karnivora("Harimau", "Hutan Tropis", 4, "rusa");
        Hewan elang = new Karnivora("Elang", "Pegunungan", 3, "tikus");
        Hewan gajah = new Herbivora("Gajah Sumatra", "Hutan Sumatra", 10, "rumput dan dedaunan");

        //Kelompok Karnivora
        System.out.println("  HEWAN KARNIVORA ");
        System.out.println("===================");

        // Menampilkan data
        harimau.info();
        harimau.bergerak();
        harimau.makan();

        System.out.println(" ");

        elang.info();
        elang.bergerak();
        elang.makan();

        System.out.println(" ");

        // Kelompok Herbivora
        System.out.println("  HEWAN HERBIVORA ");
        System.out.println("===================");

        gajah.info();
        gajah.bergerak();
        gajah.makan();
    }
}