# Implementasi Inheritance di Project
Pada studi kasus Sistem Pemesanan Restoran, konsep Inheritance (pewarisan) diterapkan untuk menghubungkan class `Makanan` dan `Minuman` dengan class `MainMenu` sebagai parent class. Tujuan penerapan Inheritance adalah agar class `Makanan` dan `Minuman` dapat menggunakan atribut serta method yang telah tersedia pada class `MainMenu`, sehingga tidak perlu membuat ulang fungsi yang sama.

Class `MainMenu` berperan sebagai parent class yang menyediakan data dasar berupa nama menu dan harga, sedangkan class `Makanan` dan `Minuman` berperan sebagai child class yang memiliki atribut tambahan sesuai jenis menu masing-masing.
### 1. Parent Class (MainMenu)
Class `MainMenu` merupakan class induk yang berisi method untuk menampilkan menu utama, daftar menu, menghitung total harga, dan menampilkan struk pembayaran. Class ini menjadi dasar bagi class `Makanan` dan `Minuman` dalam menerapkan Inheritance.

### 2. Child Class (Makanan)
Class `Makanan` merupakan subclass yang mewarisi class `MainMenu` menggunakan keyword `extends`. Selain menggunakan data nama menu dan harga dari parent class, class `Makanan` memiliki atribut tambahan berupa `tingkatPedas` untuk menyimpan informasi tingkat kepedasan makanan.

Constructor pada class `Makanan` menggunakan `super()` untuk memanggil constructor dari parent class, sehingga nama menu dan harga dapat diteruskan dan disimpan pada class `MainMenu`.

### 3. Child Class (Minuman)
Class `Minuman` juga merupakan subclass yang mewarisi class `MainMenu`. Class ini memiliki atribut tambahan berupa `dingin` dengan tipe data `boolean` untuk menunjukkan apakah minuman disajikan dalam keadaan dingin atau tidak.

Sama seperti class `Makanan`, class `Minuman` menggunakan `super()` untuk memanggil constructor parent class dalam mengatur nama menu dan harga.

### 4. Penerapan Keyword `extends` dan `super()`
Keyword `extends` digunakan untuk menghubungkan class `Makanan` dan `Minuman` dengan class `MainMenu`, sedangkan `super()` digunakan untuk memanggil constructor dari parent class.
Contoh pada class `Makanan`:

```java
public class Makanan extends MainMenu {
    private String tingkatPedas;

    public Makanan(String namaMenu, double harga, String tingkatPedas) {
        super(namaMenu, harga);
        this.tingkatPedas = tingkatPedas;
    }
}
```

Pada kode tersebut, class `Makanan` mewarisi class `MainMenu`. Constructor `super(namaMenu, harga)` digunakan untuk mengirimkan nilai nama menu dan harga ke constructor parent class, sedangkan `tingkatPedas` disimpan sebagai atribut milik class `Makanan` sendiri.

### 5. Penerapan Inheritance dalam Pemesanan
Inheritance diterapkan ketika program membuat objek `Makanan` atau `Minuman` berdasarkan pilihan pelanggan. Contohnya, ketika pelanggan memilih Nasi Goreng, program membuat objek `Makanan` dengan nama menu, harga, dan tingkat pedas.

```java
Makanan nasiGoreng = new Makanan("Nasi Goreng", 15000, "Sedang");

menu = nasiGoreng.getNamaMenu();
harga = nasiGoreng.getHarga();
```

Pada contoh tersebut, objek `nasiGoreng` dapat menggunakan method `getNamaMenu()` dan `getHarga()` yang diwarisi dari class `MainMenu`. Dengan demikian, data nama menu dan harga dapat digunakan dalam proses perhitungan total pesanan dan pembayaran.

### 6. Alur Inheritance pada Program
1. Class `MainMenu` menyediakan data dasar dan method yang digunakan dalam sistem pemesanan restoran.
2. Class `Makanan` dan `Minuman` mewarisi class `MainMenu` menggunakan keyword `extends`.
3. Constructor pada child class memanggil constructor parent class menggunakan `super()`.
4. Child class menambahkan atribut khusus, seperti `tingkatPedas` pada makanan dan `dingin` pada minuman.
5. Program membuat objek sesuai pilihan pelanggan.
6. Objek makanan atau minuman menggunakan method yang diwarisi dari parent class untuk mengambil nama menu dan harga.
7. Data tersebut digunakan untuk menghitung total harga, diskon, dan total pembayaran.

### Kesimpulan
Penerapan Inheritance pada Sistem Pemesanan Restoran dilakukan dengan menjadikan class `MainMenu` sebagai parent class dan class `Makanan` serta `Minuman` sebagai child class. Melalui keyword `extends` dan `super()`, kedua child class dapat menggunakan data serta method yang diwariskan dari parent class dan menambahkan atribut sesuai kebutuhan. Penerapan ini membantu mengurangi pengulangan kode, membuat program lebih terstruktur, dan mempermudah pengembangan sistem pemesanan restoran.
