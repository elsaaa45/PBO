package Pertemuan08;
import java.util.Scanner;

// Superclass
class Orang {
    String nama = "Andi";
    int umur = 20;
}

class Mahasiswa extends Orang {
    String nim = "20240001";
    String jurusan = "Teknik Informatika";
}

class MahasiswaS2 extends Mahasiswa {
    String tesis = "Inheritance pada Java";
}

class UtamaOrang {
    public static void main(String[] args) {
        MahasiswaS2 m = new MahasiswaS2();
        System.out.println("Nama    : " + m.nama);
        System.out.println("Umur    : " + m.umur);
        System.out.println("NIM     : " + m.nim);
        System.out.println("Jurusan : " + m.jurusan);
        System.out.println("Tesis   : " + m.tesis);
    }
}

