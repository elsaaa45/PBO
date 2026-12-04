package Pertemuan03;

import java.util.Scanner;

public class pemesanan_makanan {

    // Pertemuan 2: METHOD
    static void tampilkanPesanan(String namaPelanggan, String namaMenu, double harga, int jumlah, double total) {

        System.out.println("\n===== DATA PESANAN =====");
        System.out.println("Nama Pelanggan : " + namaPelanggan);
        System.out.println("Menu           : " + namaMenu);
        System.out.println("Harga          : Rp" + harga);
        System.out.println("Jumlah         : " + jumlah);
        System.out.println("Total Harga    : Rp" + total);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String namaPelanggan;   // Pertemuan 2: VARIABLE
        String namaMenu = "";
        double harga = 0;
        int jumlah;
        double total;
        int pilihan;

        System.out.println("===== SISTEM PEMESANAN MAKANAN =====");
        System.out.print("Nama Pelanggan : ");
        namaPelanggan = input.nextLine();

        System.out.println("\n===== DAFTAR MENU =====");  //pertemuan 3: CONTROL STATEMENT
        System.out.println("1. Nasi Goreng: Rp15000");
        System.out.println("2. Mie Goreng: Rp12000");
        System.out.println("3. Ayam Geprek: Rp18000");
        System.out.println("4. Es Teh: Rp5000");
        System.out.println("5. Es Jeruk: Rp7000");
        System.out.print("Pilih menu (1-5): ");
        pilihan = input.nextInt();

        switch (pilihan) {                 //pertemuan 3
            case 1:
                namaMenu = "Nasi Goreng";
                harga = 15000;
                break;

            case 2:
                namaMenu = "Mie Goreng";
                harga = 12000;
                break;

            case 3:
                namaMenu = "Ayam Geprek";
                harga = 18000;
                break;

            case 4:
                namaMenu = "Es Teh";
                harga = 5000;
                break;

            case 5:
                namaMenu = "Es Jeruk";
                harga = 7000;
                break;

            default:
                System.out.println("Menu tidak tersedia.");
                input.close();
                return;
        }

        System.out.print("Jumlah Pesanan : ");
        jumlah = input.nextInt();

        if (jumlah > 0) {
            total = harga * jumlah; //pertemuan 2: EXPRESSION

            tampilkanPesanan(
                namaPelanggan, namaMenu, harga, jumlah, total
            );

        } else {
            System.out.println("Jumlah pesanan harus lebih dari 0.");
        }

        input.close();
    }
}