package Pertemuan11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Masukkan saldo awal: ");
            int saldo = sc.nextInt();

            System.out.print("Masukkan jumlah penarikan: ");
            int jumlah = sc.nextInt();

            tarikSaldo(saldo, jumlah);
        } catch (InputMismatchException e) {
            System.out.println("Error: input harus berupa angka!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
