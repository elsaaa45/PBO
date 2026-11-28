package Project_individu;

import java.util.Scanner;

public class Minuman extends MainMenu { // INHERITANCE
    private boolean dingin;

    //Constructor
    public Minuman(String namaMenu, double harga, boolean dingin) {
        super(namaMenu, harga);     // memanggil constructor SUPERCLASS
        this.dingin = dingin;       // atribut milik subclass
    }

    //Getter
    public boolean Dingin() { //metthod
        return dingin;
    }
}

