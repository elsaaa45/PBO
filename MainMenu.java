package Project_individu;
<<<<<<< HEAD
=======
import java.util.Scanner;
>>>>>>> e3633972b8bd1017469776dbeda88235d3adfbc9

public class MainMenu {

    private String namaMenu;
    private double harga;

    // Constructor
    public MainMenu(String namaMenu, double harga) {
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
