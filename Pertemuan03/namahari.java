package Pertemuan03;

import java.util.Scanner;

public class namahari {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Massukkan Kode Hari: ");
        int kode = input.nextInt();

        if (kode == 0){
            System.out.println("Hari : Minggu");
        } else if (kode == 1){
            System.out.println("Hari : Senin");
        } else if (kode == 2){
            System.out.println("Hari : Selasa");
        } else if (kode == 3){
            System.out.println("Hari : Rabu");
        } else if (kode == 4){
            System.out.println ("Hari : Kamis");
        } else if (kode == 5){
            System.out.println("Hari : Jum'at");
        } else if (kode == 6){
            System.out.println("Hari : Sabtu");
        } else{
            System.out.println("Kode Tidak Valid");
        }
    }
}
