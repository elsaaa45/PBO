## Implementation Encapsulation in Case Study

Pada studi kasus Sistem Pemesanan Makanan Restoran, konsep Encapsulation diterapkan pada class `main_menu` untuk menyimpan dan mengelola data menu makanan dan minuman. Data yang digunakan berupa `namaMenu` dan `harga` dibuat dengan access modifier `private`, sehingga tidak dapat diakses atau diubah secara langsung dari luar class.

Untuk mengakses data tersebut, program menggunakan method getter dan setter. Getter digunakan untuk mengambil nilai nama menu dan harga, sedangkan setter digunakan untuk mengubah nilai dengan kondisi tertentu. Pada `setNamaMenu()`, nama menu hanya dapat diubah jika tidak kosong, sementara `setHarga()` hanya menerima harga yang lebih dari 0.

### 1. Penerapan Encapsulation pada Class `main_menu`
Pada class `main_menu`, terdapat dua atribut private yaitu `namaMenu` dan `harga`. Kedua atribut tersebut dilindungi agar akses dan perubahan data dapat dikontrol melalui method yang telah disediakan.
- **Constructor** digunakan untuk memberikan nilai awal pada nama menu dan harga ketika objek dibuat.
- **Getter** (`getNamaMenu()` dan `getHarga()`) digunakan untuk mengambil nilai atribut.
- **Setter** (`setNamaMenu()` dan `setHarga()`) digunakan untuk mengubah nilai atribut dengan validasi tertentu.

### 2. Penerapan Encapsulation pada Program Pemesanan
Pada file `pemesanan_makanan`, konsep Encapsulation digunakan ketika program membuat objek `menuDipilih` berdasarkan menu yang dipilih oleh pelanggan. Objek tersebut dibuat dari class `main_menu` dan menyimpan data nama menu serta harga.
Contohnya, ketika pelanggan memilih menu Nasi Goreng, program membuat objek dengan nama menu "Nasi Goreng" dan harga 15000. Data tersebut kemudian diambil menggunakan method getter:

```java
menu = menuDipilih.getNamaMenu();
harga = menuDipilih.getHarga();
```
Dengan cara tersebut, program `pemesanan_makanan` tidak mengakses atribut `namaMenu` dan `harga` secara langsung, melainkan melalui method yang tersedia pada class `main_menu`.

### 3. Alur Penerapan Encapsulation
1. Pelanggan memilih menu yang tersedia pada program.
2. Program membuat objek `main_menu` sesuai pilihan pelanggan.
3. Constructor menyimpan nama menu dan harga ke dalam atribut private.
4. Program mengambil data nama menu dan harga menggunakan getter.
5. Data harga digunakan untuk menghitung total pesanan, diskon, dan total pembayaran.
6. Data pesanan ditampilkan kepada pelanggan.

### 4. Kesimpulan
Penerapan Encapsulation pada Sistem Pemesanan Makanan Restoran dilakukan dengan menyimpan atribut `namaMenu` dan `harga` sebagai private serta menggunakan getter dan setter untuk mengakses dan mengubah data. Dengan konsep ini, data menu menjadi lebih terkontrol karena tidak dapat diakses secara langsung dari luar class. Selain itu, validasi pada setter membantu mencegah perubahan data yang tidak sesuai, sehingga program menjadi lebih terstruktur dan mudah dikelola.
