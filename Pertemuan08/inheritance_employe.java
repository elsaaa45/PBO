package Pertemuan08;

import java.util.Scanner;
class Employee {
    String nama = "Employee";
    int gaji = 8000000;
}
// Sub Class 1 (dari slide)
class Dosen extends Employee {
    int bonus = 5000000;
}
// Sub Class 2 (tambahan)
class Staff extends Employee {
    int lembur = 1500000;
}
// Sub Class 3 (tambahan)
class Manajer extends Employee {
    int bonus = 10000000;
}
// Multilevel: Manager -> Director
class Direktur extends Manajer {
    int tunjangan = 15000000;
}

class MainEmployee {
    public static void main(String[] args) {
        Dosen l = new Dosen();
        System.out.println("Dosen");
        System.out.println("Gaji: " + l.gaji + "\nBonus: " + l.bonus);

        Staff s = new Staff();
        System.out.println("\nStaff");
        System.out.println("Gaji: " + s.gaji + "\nLembur: " + s.lembur);

        Manajer m = new Manajer();
        System.out.println("\nManajer");
        System.out.println("Gaji: " + m.gaji + "\nBonus: " + m.bonus);

        Direktur d = new Direktur();
        System.out.println("\nDirektur");
        System.out.println("Gaji: " + d.gaji + "\nBonus: " + d.bonus
                + "\nTunjangan: " + d.tunjangan);
    }
}