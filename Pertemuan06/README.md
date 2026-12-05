# Implementasi Encapsulation di Project

Pada studi kasus Sistem Pemesanan Makanan Restoran, konsep Encapsulation (enkapsulasi) diterapkan pada class `main_menu` untuk melindungi data nama menu dan harga. Tujuan penerapan Encapsulation adalah membatasi akses langsung terhadap atribut serta mengatur perubahan data melalui method yang telah disediakan.
Class `main_menu` berperan sebagai class yang menyimpan atribut `namaMenu` dan `harga` dengan access modifier `private`. Data tersebut hanya dapat diakses melalui method getter dan diubah melalui method setter. Dengan demikian, data menu dapat dikelola dengan lebih aman dan terstruktur.

### 1. Penerapan Encapsulation pada Class `main_menu`
Class `main_menu` memiliki dua atribut, yaitu `namaMenu` bertipe `String` dan `harga` bertipe `double`. Kedua atribut menggunakan access modifier `private` agar tidak dapat diakses secara langsung dari luar class.

```java
public class main_menu {

    private String namaMenu;
    private double harga;

}
```

Penggunaan `private` bertujuan untuk melindungi data agar perubahan nilai atribut tidak dilakukan secara langsung dari class lain.

### 2. Constructor pada Class `main_menu`
Constructor digunakan untuk memberikan nilai awal pada atribut `namaMenu` dan `harga` ketika objek dibuat.

```java
public main_menu(String namaMenu, double harga) {
    this.namaMenu = namaMenu;
    this.harga = harga;
}
```

Pada kode tersebut, nilai nama menu dan harga diberikan ketika program membuat objek baru. Contohnya, saat pelanggan memilih Nasi Goreng, objek dibuat dengan nama menu "Nasi Goreng" dan harga 15000.

### 3. Penerapan Method Getter
Method getter digunakan untuk mengambil atau membaca nilai atribut yang memiliki access modifier `private`.

```java
public String getNamaMenu() {
    return namaMenu;
}

public double getHarga() {
    return harga;
}
```

Method `getNamaMenu()` digunakan untuk mengambil nama menu, sedangkan `getHarga()` digunakan untuk mengambil harga menu. Kedua method tersebut memungkinkan class `pemesanan_makanan` mendapatkan data tanpa mengakses atribut secara langsung.

### 4. Penerapan Method Setter
Method setter digunakan untuk mengubah nilai atribut yang bersifat `private`. Pada program ini, setter dilengkapi dengan validasi agar data yang dimasukkan sesuai dengan ketentuan.

```java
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
```

Pada method `setNamaMenu()`, perubahan nama hanya diterima jika nilai tidak kosong atau `null`. Sementara itu, method `setHarga()` hanya menerima harga yang lebih dari 0. Validasi ini bertujuan untuk menjaga agar data yang tersimpan tetap valid.
### 5. Penerapan Encapsulation dalam Pemesanan
Encapsulation diterapkan ketika pelanggan memilih menu pada class `pemesanan_makanan`. Program membuat objek `main_menu` berdasarkan pilihan pelanggan, kemudian mengambil nama menu dan harga menggunakan method getter.
Contohnya:

```java
case 1:
    menuDipilih = new main_menu("Nasi Goreng", 15000);
    break;

menu = menuDipilih.getNamaMenu();
harga = menuDipilih.getHarga();
```

Pada kode tersebut, objek `menuDipilih` menyimpan data nama menu dan harga. Selanjutnya, method `getNamaMenu()` dan `getHarga()` digunakan untuk mengambil data tersebut agar dapat diproses dalam perhitungan total harga pesanan.

### 6. Alur Encapsulation pada Program
1. Class `main_menu` menyimpan atribut `namaMenu` dan `harga` menggunakan access modifier `private`.
2. Constructor digunakan untuk memberikan nilai awal nama menu dan harga ketika objek dibuat.
3. Method getter digunakan untuk mengambil data nama menu dan harga.
4. Method setter digunakan untuk mengubah data dengan melakukan validasi terlebih dahulu.
5. Pelanggan memilih menu melalui class `pemesanan_makanan`.
6. Program membuat objek `main_menu` sesuai pilihan pelanggan.
7. Data nama menu dan harga diambil menggunakan method getter.
8. Data tersebut digunakan untuk menghitung total harga, diskon, dan total pembayaran.

## Kesimpulan
Penerapan Encapsulation pada Sistem Pemesanan Makanan Restoran dilakukan dengan menggunakan access modifier `private` pada atribut `namaMenu` dan `harga` di class `main_menu`. Method getter digunakan untuk mengambil data, sedangkan method setter digunakan untuk mengubah data dengan validasi tertentu. Penerapan konsep ini membantu melindungi data dari akses langsung, menjaga validitas nilai atribut, serta membuat program lebih aman, terstruktur, dan mudah dikelola.
