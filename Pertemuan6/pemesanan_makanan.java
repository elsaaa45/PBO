package Pertemuan6;
import java.util.Scanner;

public class pemesanan_makanan {

    static void tampilkanMenu() {
        System.out.println("===DAFTAR MENU===");
        System.out.println("1. Nasi Goreng: RP15000");
        System.out.println("2. Mie Goreng: RP12000");
        System.out.println("3. Ayam Geprek: RP18000");
        System.out.println("4. Es Teh: RP5000");
        System.out.println("5. Es Jeruk: RP7000");
    }

    static double hitungTotal(double harga, int jumlah) {
        return harga * jumlah;
    }

    static void tampilkanPesanan(String nama, String menu,
            double harga, int jumlah, double total,
            double diskon, double totalBayar) {

        System.out.println("===DATA PESANAN===");
        System.out.println("Nama Pelanggan : " + nama);
        System.out.println("Menu           : " + menu);
        System.out.println("Harga          : " + harga);
        System.out.println("Jumlah         : " + jumlah);
        System.out.println("--------------------------");
        System.out.println("Total Harga    : " + total);
        System.out.println("Diskon         : " + diskon);
        System.out.println("Total Bayar    : " + totalBayar);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama, menu;
        double harga, total, diskon, totalBayar;
        int pilihan, jumlah;

        System.out.println("===SISTEM PEMESANAN MAKANAN RESTORAN===");
        System.out.print("Nama Pelanggan: ");
        nama = input.nextLine();

        tampilkanMenu();

        System.out.print("Pilihan Menu: ");
        pilihan = input.nextInt();
        main_menu menuDipilih;

        switch (pilihan) {
            case 1:
                menuDipilih = new main_menu("Nasi Goreng", 15000);
                break;
            case 2:
                menuDipilih = new main_menu("Mie Goreng", 12000);
                break;
            case 3:
                menuDipilih = new main_menu("Ayam Geprek", 18000);
                break;
            case 4:
                menuDipilih = new main_menu("Es Teh", 5000);
                break;
            case 5:
                menuDipilih = new main_menu("Es Jeruk", 7000);
                break;
            default:
                System.out.println("Menu tidak tersedia.");
                input.close();
                return;
        }

        menu = menuDipilih.getNamaMenu();
        harga = menuDipilih.getHarga();

        System.out.print("Jumlah Pesanan: ");
        jumlah = input.nextInt();

        if (jumlah <= 0) {
            System.out.println("Jumlah pesanan harus lebih dari 0.");
        } else {
            total = hitungTotal(harga, jumlah);

            if (total >= 50000) {
                diskon = total * 0.10;
            } else {
                diskon = 0;
            }

            totalBayar = total - diskon;

            tampilkanPesanan(nama, menu, harga, jumlah,
                    total, diskon, totalBayar);
        }

        input.close();
    }
}
