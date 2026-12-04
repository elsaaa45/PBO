package Pertemuan04;
import java.util.Scanner;

public class pemesanan_makanan {
    static void tampilkanMenu() {
        System.out.println("\n===== DAFTAR MENU =====");
        System.out.println("1. Nasi Goreng : Rp15000");
        System.out.println("2. Mie Goreng  : Rp12000");
        System.out.println("3. Ayam Geprek : Rp18000");
        System.out.println("4. Es Teh      : Rp5000");
        System.out.println("5. Es Jeruk    : Rp7000");
    }

    static double hitungTotal(double harga, int jumlah) {
        return harga * jumlah;
    }

    static void tampilkanPesanan(String nama, String menu, double harga, int jumlah, double total) {
        System.out.println("\n===== DATA PESANAN =====");
        System.out.println("Nama Pelanggan : " + nama);
        System.out.println("Menu           : " + menu);
        System.out.println("Harga          : Rp" + harga);
        System.out.println("Jumlah         : " + jumlah);
        System.out.println("Total Harga    : Rp" + total);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama, menu = "";
        double harga = 0, total;
        int pilihan, jumlah;

        System.out.println("===SISTEM PEMESANAN MAKANAN RESTO ====");
        System.out.print("Nama Pelanggan: ");
        nama = input.nextLine();

        tampilkanMenu();

        System.out.print("Pilihan Menu: ");
        pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                menu = "Nasi Goreng";
                harga = 15000;
                break;
            case 2:
                menu = "Mie Goreng";
                harga = 12000;
                break;
            case 3:
                menu = "Ayam Geprek";
                harga = 18000;
                break;
            case 4:
                menu = "Es Teh";
                harga = 5000;
                break;
            case 5:
                menu = "Es Jeruk";
                harga = 7000;
                break;
            default:
                System.out.println("Menu tidak tersedia.");
                input.close();
                return;
        }

        System.out.print("Jumlah Pesanan: ");
        jumlah = input.nextInt();

        if (jumlah <= 0) {
            System.out.println("Jumlah pesanan harus lebih dari 0.");
        } else {
            total = hitungTotal(harga, jumlah);
            tampilkanPesanan(nama, menu, harga, jumlah, total);
        }
        input.close();
    }
}