package Pertemuan03;

import java.util.Scanner;

public class bilanganterbesar {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Bilangan Pertama: ");
        int bilangan1 = input.nextInt();

        System.out.print("Masukkan Bilangan Kedua: ");
        int bilangan2 = input.nextInt();

        if(bilangan1 > bilangan2){
            System.out.println("Bilangan Terbesar Adalah: " + bilangan1);
        } else if (bilangan2 > bilangan1) {
            System.out.println("Bilangan Terbesar Adalah: " + bilangan2);
        } else {
            System.out.println("Bilangan Terbesar adalah");
        }
    }
    
}
