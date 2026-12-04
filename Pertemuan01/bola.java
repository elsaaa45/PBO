package Pertemuan01;
import java.util.Scanner;

public class bola {
    public static void main (String [] args) {

      Scanner input = new Scanner(System.in);

        double r, luas;

        System.out.println("Luas Bola");
        System.out.print("Masukkan jari-jari: ");
        r = input.nextDouble();

        luas= 4*Math.PI*r*r;

        System.out.print("Luas Bola : " + Math.ceil(luas));

    }

}



