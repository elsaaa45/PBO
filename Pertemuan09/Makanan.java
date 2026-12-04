package Pertemuan09;

import java.util.Scanner;

public class Makanan extends MainMenu { // INHERITANCE

    private String tingkatPedas;

    // Constructor
    public Makanan(String namaMenu, double harga,
            String tingkatPedas) {

        super(namaMenu, harga); // memanggil constructor superclass
        this.tingkatPedas = tingkatPedas; // atribut milik subclass
    }

    // Getter
    public String getTingkatPedas() { // method
        return tingkatPedas;
    }
}