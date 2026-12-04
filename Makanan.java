package Project_individu;

import Pertemuan09.MainMenu;

public class Makanan extends MainMenu { // INHERITANCE
    private String  tingkatPedas;

    //Constructor
    public Makanan(String NamaMenu, double harga, String tingkatPedas) {
        super(NamaMenu, harga);            // memanggil constructor SUPERCLASS
        this.tingkatPedas = tingkatPedas;  // atribut milik subclass
    }

    //Getter
    public String getTingkatPedas() {  //method
        return tingkatPedas;
    }
}

