<<<<<<< HEAD
package Project_individu;

import java.util.Scanner;

public class Pemesanan_makanan {

    static void tampilkanMenuUtama() {
        System.out.println("=========================");
        System.out.println("SISTEM PEMESANAN RESTORAN");
        System.out.println("=========================");
        System.out.println("1. Pemesanan Makanan");
        System.out.println("2. Lihat Struk Pembayaran");
        System.out.println("3. Keluar");
    }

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

    static void tampilkanPesanan(String nama, String kategori,
            String menu, double harga, int jumlah,
            double total, double diskon, double totalBayar) {

        System.out.println("\n===STRUK PEMBAYARAN===");
        System.out.println("Nama Pelanggan : " + nama);
        System.out.println("Kategori       : " + kategori);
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

        String nama = "", menu = "", kategori = "";
        double harga = 0, total = 0, diskon = 0,
               totalBayar = 0;

        int pilihanUtama, pilihan, jumlah = 0;
        boolean pesananAda = false;
        boolean menuValid;

        do {
            tampilkanMenuUtama();

            System.out.print("Pilihan: ");
            pilihanUtama = input.nextInt();
            input.nextLine();

            if (pilihanUtama == 1) {
                pesananAda = false;
                menuValid = true;

                System.out.println("\n===DATA PESANAN===");
                System.out.print("Nama Pelanggan: ");
                nama = input.nextLine();

                tampilkanMenu();

                System.out.print("Pilihan Menu: ");
                pilihan = input.nextInt();

                switch (pilihan) {
                    case 1:
                        Makanan nasiGoreng = new Makanan(
                                "Nasi Goreng", 15000, "Sedang");
                        menu = nasiGoreng.getNamaMenu();
                        harga = nasiGoreng.getHarga();
                        kategori = "Makanan";
                        break;

                    case 2:
                        Makanan mieGoreng = new Makanan(
                                "Mie Goreng", 12000, "Sedang");
                        menu = mieGoreng.getNamaMenu();
                        harga = mieGoreng.getHarga();
                        kategori = "Makanan";
                        break;

                    case 3:
                        Makanan ayamGeprek = new Makanan(
                                "Ayam Geprek", 18000, "Pedas");
                        menu = ayamGeprek.getNamaMenu();
                        harga = ayamGeprek.getHarga();
                        kategori = "Makanan";
                        break;

                    case 4:
                        Minuman esTeh = new Minuman(
                                "Es Teh", 5000, true);
                        menu = esTeh.getNamaMenu();
                        harga = esTeh.getHarga();
                        kategori = "Minuman";
                        break;

                    case 5:
                        Minuman esJeruk = new Minuman(
                                "Es Jeruk", 7000, true);
                        menu = esJeruk.getNamaMenu();
                        harga = esJeruk.getHarga();
                        kategori = "Minuman";
                        break;

                    default:
                        System.out.println("Menu Tidak Tersedia.");
                        menuValid = false;
                }

                if (menuValid) {
                    System.out.print("Jumlah Pesanan: ");
                    jumlah = input.nextInt();

                    if (jumlah <= 0) {
                        System.out.println(
                                "Jumlah pesanan harus lebih dari 0.");
                    } else {
                        total = hitungTotal(harga, jumlah);

                        if (total >= 50000) {
                            diskon = total * 0.10;
                        } else {
                            diskon = 0;
                        }

                        totalBayar = total - diskon;
                        pesananAda = true;

                        System.out.println(
                                "\nPesanan berhasil dibuat!");
                    }
                }

            } else if (pilihanUtama == 2) {

                if (pesananAda) {
                    tampilkanPesanan(nama, kategori, menu, harga,
                            jumlah, total, diskon, totalBayar);
                } else {
                    System.out.println("\nBelum ada pesanan.");
                }

            } else if (pilihanUtama == 3) {
                System.out.println(
                        "Terima kasih atas Kunjungan Anda!");

            } else {
                System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihanUtama != 3);

        input.close();
    }
}

=======
package Project_individu;

import java.util.Scanner;

public class Pemesanan_makanan {

    static void tampilkanMenuUtama() {
        System.out.println("=========================");
        System.out.println("SISTEM PEMESANAN RESTORAN");
        System.out.println("=========================");
        System.out.println("1. Pemesanan Makanan");
        System.out.println("2. Lihat Struk Pembayaran");
        System.out.println("3. Keluar");
    }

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

    static void tampilkanPesanan(String nama, String kategori,
            String menu, double harga, int jumlah,
            double total, double diskon, double totalBayar) {

        System.out.println("\n===STRUK PEMBAYARAN===");
        System.out.println("Nama Pelanggan : " + nama);
        System.out.println("Kategori       : " + kategori);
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

        String nama = "", menu = "", kategori = "";
        double harga = 0, total = 0, diskon = 0,
               totalBayar = 0;

        int pilihanUtama, pilihan, jumlah = 0;
        boolean pesananAda = false;
        boolean menuValid;

        do {
            tampilkanMenuUtama();

            System.out.print("Pilihan: ");
            pilihanUtama = input.nextInt();
            input.nextLine();

            if (pilihanUtama == 1) {
                pesananAda = false;
                menuValid = true;

                System.out.println("\n===DATA PESANAN===");
                System.out.print("Nama Pelanggan: ");
                nama = input.nextLine();

                tampilkanMenu();

                System.out.print("Pilihan Menu: ");
                pilihan = input.nextInt();

                switch (pilihan) {
                    case 1:
                        Makanan nasiGoreng = new Makanan(
                                "Nasi Goreng", 15000, "Sedang");
                        menu = nasiGoreng.getNamaMenu();
                        harga = nasiGoreng.getHarga();
                        kategori = "Makanan";
                        break;

                    case 2:
                        Makanan mieGoreng = new Makanan(
                                "Mie Goreng", 12000, "Sedang");
                        menu = mieGoreng.getNamaMenu();
                        harga = mieGoreng.getHarga();
                        kategori = "Makanan";
                        break;

                    case 3:
                        Makanan ayamGeprek = new Makanan(
                                "Ayam Geprek", 18000, "Pedas");
                        menu = ayamGeprek.getNamaMenu();
                        harga = ayamGeprek.getHarga();
                        kategori = "Makanan";
                        break;

                    case 4:
                        Minuman esTeh = new Minuman(
                                "Es Teh", 5000, true);
                        menu = esTeh.getNamaMenu();
                        harga = esTeh.getHarga();
                        kategori = "Minuman";
                        break;

                    case 5:
                        Minuman esJeruk = new Minuman(
                                "Es Jeruk", 7000, true);
                        menu = esJeruk.getNamaMenu();
                        harga = esJeruk.getHarga();
                        kategori = "Minuman";
                        break;

                    default:
                        System.out.println("Menu Tidak Tersedia.");
                        menuValid = false;
                }

                if (menuValid) {
                    System.out.print("Jumlah Pesanan: ");
                    jumlah = input.nextInt();

                    if (jumlah <= 0) {
                        System.out.println(
                                "Jumlah pesanan harus lebih dari 0.");
                    } else {
                        total = hitungTotal(harga, jumlah);

                        if (total >= 50000) {
                            diskon = total * 0.10;
                        } else {
                            diskon = 0;
                        }

                        totalBayar = total - diskon;
                        pesananAda = true;

                        System.out.println(
                                "\nPesanan berhasil dibuat!");
                    }
                }

            } else if (pilihanUtama == 2) {

                if (pesananAda) {
                    tampilkanPesanan(nama, kategori, menu, harga,
                            jumlah, total, diskon, totalBayar);
                } else {
                    System.out.println("\nBelum ada pesanan.");
                }

            } else if (pilihanUtama == 3) {
                System.out.println(
                        "Terima kasih atas Kunjungan Anda!");

            } else {
                System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihanUtama != 3);

        input.close();
    }
}
>>>>>>> e3633972b8bd1017469776dbeda88235d3adfbc9
