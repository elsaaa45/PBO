package Pertemuan07;

import java.util.Scanner;

public class CallFrames_Reference {
    public static class Mahasiswa{
        String nama;
        Mahasiswa(String nama) {
            this.nama = nama;
        }
    }

    public static void main(String[] args) {
        Mahasiswa mahasiswa1 = new Mahasiswa("Elsa"); //membuat objek menggunakan keyword new

        Mahasiswa mahasiswa2 = mahasiswa1;

        // Referensi sebelum berubah
        System.out.println("Sebelum referensi berubah");
        System.out.println("Nama mahasiswa1: " + mahasiswa1.nama);
        System.out.println("Nama mahasiswa2: " + mahasiswa2.nama);

        mahasiswa2 = new Mahasiswa("Rani"); //mengubah nama melalui mahasiswa1
        
        // Referensi setelah berubah
        System.out.println("\nSetelah referensi berubah:");
        System.out.println("mahasiswa1: " + mahasiswa1.nama);
        System.out.println("mahasiswa2: " + mahasiswa2.nama);

    }
}
