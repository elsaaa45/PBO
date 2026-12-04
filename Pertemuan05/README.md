## Encapsulation
Encapsulation merupakan salah satu konsep dalam Pemrograman Berorientasi Objek (PBO) yang digunakan untuk melindungi data dalam suatu class agar tidak dapat diakses atau diubah secara langsung dari luar class. Konsep ini dilakukan dengan membatasi akses terhadap atribut dan menyediakan method tertentu untuk mengakses atau mengubah data tersebut.

Dalam Java, Encapsulation biasanya diterapkan dengan menggunakan access modifier `private` pada atribut serta method `getter` dan `setter` untuk mengakses atau mengubah nilai atribut.
### 1. Private
private digunakan untuk membatasi akses terhadap atribut agar hanya dapat diakses secara langsung di dalam class yang sama.

### 2. Getter
Getter merupakan method yang digunakan untuk mengambil atau membaca nilai dari atribut yang bersifat private.

### 3. Setter
Setter merupakan method yang digunakan untuk mengubah nilai dari atribut yang bersifat private.

### Contoh Encapsulation
```java
class Mahasiswa {
    private String nama;

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }
}
```
Pada contoh tersebut, atribut `nama` dibuat `private` sehingga tidak dapat diakses secara langsung dari luar class `Mahasiswa`. Method `setNama()` digunakan untuk mengatur nilai nama, sedangkan `getNama()` digunakan untuk mengambil nilai nama.
