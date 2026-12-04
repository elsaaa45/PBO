package Pertemuan07;
import java.util.Scanner;

public class Calling_Sequence {
    public static void main (String[] args) {
        System.out.println("1.Progam dimulai");
        methodPertama(); // memanggil method pertama

        System.out.println("4.Progam Selesai");
         methodKedua();
    }

    static void methodPertama() {
        System.out.println("2.Progam sedang diproses");
        methodKedua(); //method satu memanggil method kedua

        // Baris ini berjalan setelah methodKedua selesai
        System.out.println("3.Progam berhasil dijalankan");
    }

    static void methodKedua() { 
        System.out.println("Progam telah dijalankan");
    }
}
