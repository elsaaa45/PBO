package Pertemuan03;

import java.util.Scanner;

public class diskonpembelian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Jumlah Pembelian: RP.");
        double pembelian = input.nextDouble();
        
        double diskon;

        if (pembelian >= 500000){
            diskon = 0.25;
        } else if (pembelian >= 300000){
            diskon = 0.15;
        } else {
            diskon = 0.0;
        }

        double jumlahDiskon = pembelian * diskon;
        double totalBayar = pembelian - jumlahDiskon;

        System.out.println("\n=== Detail Pembelian ===");
        System.out.println("Diskon: " +(diskon * 100) + "%");
        System.out.println("Jumlah Diskon: Rp." + jumlahDiskon);
        System.out.println("Total Bayar: Rp." + totalBayar);
    }
}
