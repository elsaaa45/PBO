# Memory Management
Memory Management (manajemen memori) merupakan proses pengelolaan memori yang digunakan oleh program ketika dijalankan. Dalam Java, memory management berfungsi untuk mengatur penyimpanan data, objek, dan variabel selama program berjalan, serta membantu menghapus data yang sudah tidak digunakan.

Java memiliki pengelolaan memori otomatis melalui Garbage Collector (GC), sehingga kita tidak perlu menghapus objek dari memori secara manual seperti pada beberapa bahasa pemrograman lainnya.
### 1. Stack Memory
Stack Memory digunakan untuk menyimpan variabel lokal, parameter method, dan informasi pemanggilan method. Ketika suatu method dipanggil, data yang berkaitan dengan method tersebut akan disimpan di stack. Setelah method selesai dijalankan, data pada stack akan dibersihkan secara otomatis.

### 2. Heap Memory
Heap Memory merupakan area memori yang digunakan untuk menyimpan objek yang dibuat menggunakan keyword `new`. Objek yang dibuat dalam program Java akan disimpan di heap, sedangkan variabel yang menyimpan referensi terhadap objek tersebut dapat berada di stack jika merupakan variabel lokal.

### 3. Garbage Collector
Garbage Collector (GC) merupakan mekanisme otomatis dalam Java yang membantu menghapus objek dari Heap Memory ketika objek tersebut sudah tidak dapat dijangkau atau digunakan oleh program. Proses ini membantu mengelola penggunaan memori agar tidak terus dipenuhi oleh objek yang sudah tidak diperlukan.
