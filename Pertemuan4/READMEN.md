# Function dan Parameter
## Pengertian
Function atau dalam Java lebih dikenal sebagai Method, merupakan kumpulan perintah yang dibuat untuk menjalankan tugas tertentu. Method digunakan agar kode program lebih terorganisir, mudah dipahami, dan dapat digunakan kembali tanpa harus menuliskan perintah yang sama berulang kali.
Parameter adalah variabel yang digunakan untuk menerima data atau nilai dari luar method. Dengan adanya parameter, method dapat menjalankan tugas menggunakan data yang berbeda sesuai dengan nilai yang diberikan ketika method dipanggil.

### 1. Function (Method)
Method berisi perintah yang akan dijalankan ketika method tersebut dipanggil. Method dapat melakukan suatu proses atau mengembalikan nilai melalui `return`.

Contoh:
static void tampilkanPesan() {
    System.out.println("Selamat datang!");
}
Method `tampilkanPesan()` digunakan untuk menampilkan pesan selamat datang ketika dipanggil.

### 2. Parameter
Parameter digunakan untuk menerima data yang diberikan ketika method dipanggil. Data tersebut dapat digunakan untuk melakukan proses tertentu di dalam method.

Contoh:
static void tampilkanNama(String nama) {
    System.out.println("Nama: " + nama);
}
Pada contoh tersebut, `String nama` merupakan parameter yang digunakan untuk menerima teks berupa nama.

### Kesimpulan
Function atau method digunakan untuk menjalankan tugas tertentu dalam program, sedangkan parameter berfungsi untuk memberikan data yang dibutuhkan oleh method. Keduanya membantu membuat kode lebih terstruktur, fleksibel, dan mudah digunakan kembali.
