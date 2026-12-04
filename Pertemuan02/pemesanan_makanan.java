package Pertemuan02;
import java.util.Scanner;
public class pemesanan_makanan {

    // Method untuk menampilkan daftar menu
    static void tampilkanMenu() {
        System.out.println("\n===== DAFTAR MENU =====");
        System.out.println("1. Nasi Goreng: Rp15000");
        System.out.println("2. Mie Goreng: Rp12000");
        System.out.println("3. Ayam Geprek: Rp18000");
        System.out.println("4. Es Teh: Rp5000");
        System.out.println("5. Es Jeruk: Rp7000");
    }
    // Method untuk mendapatkan nama menu berdasarkan pilihan
    static String getNamaMenu(int pilihan) {
        switch (pilihan) {
            case 1: return "Nasi Goreng";
            case 2: return "Mie Goreng";
            case 3:
                return "Ayam Geprek";
            case 4:
                return "Es Teh";
            case 5:
                return "Es Jeruk";
            default:
                return "Menu tidak tersedia";
        }
    }

    // Method untuk mendapatkan harga berdasarkan pilihan
    static double getHarga(int pilihan) {
        switch (pilihan) {
            case 1:
                return 15000;
            case 2:
                return 12000;
            case 3:
                return 18000;
            case 4:
                return 5000;
            case 5:
                return 7000;
            default:
                return 0;
        }
    }

    // Method untuk menghitung total harga
    static double hitungTotal(double harga, int jumlah) {
        return harga * jumlah;
    }

    // Method untuk menampilkan data pesanan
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

        String namaPelanggan;
        String namaMenu;
        double harga;
        double total;
        int pilihan;
        int jumlah;

        System.out.println("===== SISTEM PEMESANAN MAKANAN =====");
        // Input nama pelanggan
        System.out.print("Nama Pelanggan : ");
        namaPelanggan = input.nextLine();

        // Menampilkan menu
        tampilkanMenu();

        // Input pilihan menu
        System.out.print("Pilih menu (1-5): ");
        pilihan = input.nextInt();

        // Mengecek pilihan menu
        if (pilihan < 1 || pilihan > 5) {
            System.out.println("Menu tidak tersedia.");
            input.close();
            return;
        }

        // Mengambil nama dan harga melalui method
        namaMenu = getNamaMenu(pilihan);
        harga = getHarga(pilihan);

        // Input jumlah
        System.out.print("Jumlah Pesanan : ");
        jumlah = input.nextInt();

        // Mengecek jumlah
        if (jumlah <= 0) {
            System.out.print ("Jumlah pesanan harus lebih dari 0.");
            input.close();
            return;
        }

        // Menghitung total menggunakan method
        total = hitungTotal(harga, jumlah);

        // Menampilkan hasil
        tampilkanPesanan(
            namaPelanggan,
            namaMenu,
            harga,
            jumlah,
            total
        );

        input.close();
    }
}