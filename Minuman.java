package Project_individu;
<<<<<<< HEAD
=======

>>>>>>> e3633972b8bd1017469776dbeda88235d3adfbc9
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