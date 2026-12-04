package soal_sedang;

public class main_menu {
    private String namaMenu;
    private double harga;
    private int stok;

    private static final int STOK_MAKSIMAL = 100;

    // Constructor 1: stok default 10
    public main_menu(String namaMenu, double harga) {
        this(namaMenu, harga, 10);
    }

    // Constructor 2 (overloading): stok bisa ditentukan
    public main_menu(String namaMenu, double harga, int stok) {
        this.namaMenu = namaMenu;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter
    public String getNamaMenu() {
        return namaMenu;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // Setter
    public void setNamaMenu(String namaMenu) {
        if (namaMenu != null && !namaMenu.trim().isEmpty()) {
            this.namaMenu = namaMenu;
        }
    }

    public void setHarga(double harga) {
        if (harga > 0) {
            this.harga = harga;
        }
    }

    // Stok tidak punya setter bebas, hanya lewat dua method ini
    public boolean kurangiStok(int jumlah) {
        if (jumlah > 0 && jumlah <= stok) {
            stok -= jumlah;
            return true;
        }
        return false;
    }

    public boolean tambahStok(int jumlah) {
        if (jumlah > 0 && stok + jumlah <= STOK_MAKSIMAL) {
            stok += jumlah;
            return true;
        }
        return false;
    }
}