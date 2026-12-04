package Pertemuan01;
import java.util.Scanner;

public class bangundatar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Hasil Perhitungan Quiz");
        

        // A. Luas Segitiga
        System.out.println("a.Luas Segitiga");
        System.out.print("alas:");
        double alas = input.nextDouble();

        
        System.out.print("tinggi:");
        double tinggi = input.nextDouble();

        double luasSegitiga = 0.5 * alas * tinggi;
        System.out.println("Luas Segitiga = " + luasSegitiga);


        // B. Luas Persegi Panjang
        System.out.println("\nb.Luas Persegi Panjang");
        System.out.print("panjang: ");
        double panjang = input.nextDouble();

        System.out.print("Masukkan lebar: ");
        double lebar = input.nextDouble();

        double luasPersegiPanjang = panjang * lebar;
        System.out.println("Luas Persegi Panjang = " + luasPersegiPanjang);


        // C. Keliling Lingkaran
        System.out.println("\nc.Keliling Lingkaran");
        System.out.print("Masukkan jari-jari: ");
        double jariJari = input.nextDouble();

        double kelilingLingkaran = 2 * Math.PI * jariJari;

        System.out.println("Keliling lingkaran = " + kelilingLingkaran);

        
        input.close();
    }



}