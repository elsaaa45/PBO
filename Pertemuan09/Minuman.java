package Pertemuan09;
import java.util.Scanner;

public class Minuman extends MainMenu { // INHERITANCE

    private boolean dingin;

    // Constructor
    public Minuman(String namaMenu, double harga,
            boolean dingin) {

        super(namaMenu, harga); // memanggil constructor superclass
        this.dingin = dingin; // atribut milik subclass
    }

    // Getter
    public boolean Dingin() { // method
        return dingin;
    }
}