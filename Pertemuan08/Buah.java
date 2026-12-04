package Pertemuan08;
import java.util.Scanner;

class Buah {
    String nama;
}
class BuahLokal extends Buah {
    String daerah;
}

class BuahImpor extends Buah {
    String negara;
}

class UtamaBuah {
    public static void main(String[] args) {
        BuahLokal l = new BuahLokal();
        l.nama = "Mangga";
        l.daerah = "Indramayu";

        BuahImpor i = new BuahImpor();
        i.nama = "Apel";
        i.negara = "Amerika Serikat";

        System.out.println("Buah Lokal : " + l.nama + " dari " + l.daerah);
        System.out.println("Buah Impor : " + i.nama + " dari " + i.negara);
    }
}

