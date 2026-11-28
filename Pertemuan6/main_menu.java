package Pertemuan6;

import java.util.Scanner;

public class main_menu {

    private String namaMenu;
    private double harga;

    // Constructor
    public main_menu(String namaMenu, double harga) {
        this.namaMenu = namaMenu;
        this.harga = harga;
    }

    // Getter
    public String getNamaMenu() {
        return namaMenu;
    }

    public double getHarga() {
        return harga;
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
}
