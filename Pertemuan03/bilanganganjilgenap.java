package Pertemuan03;

import java.util.Scanner;

public class bilanganganjilgenap {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Bilangan: ");
        int bilangan = input.nextInt();

        if (bilangan % 2 == 0){
            System.out.println(bilangan + " adalah bilangan genap");
        } else {
            System.out.println(bilangan + " adalah bilangan ganjil");
        }
    }
}
