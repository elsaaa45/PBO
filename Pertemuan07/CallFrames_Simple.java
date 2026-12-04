package Pertemuan07;
import java.util.Scanner;

public class CallFrames_Simple {
    public static void main(String [] args) {
        int angka =15; //variabel lokal milik method main

        System.out.println("Nilai di main: "+ angka);
        hitung(); //memanggil method hitung

        System.out.println("Nilai di main setelah angka di hitung: " + angka);
    }

    static void hitung(){
        int angka = 50; //variabel angka ini berbeda dengan method variabel main
        System.out.println("Nilai di hitung: " + angka);
    }
    
}
