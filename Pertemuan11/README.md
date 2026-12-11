# Laporan Praktikum Exception Handling (Java)

## Daftar Isi

1. [Deskripsi Singkat](#deskripsi-singkat)
2. [Konsep Dasar](#konsep-dasar)
3. [Struktur Proyek](#struktur-proyek)
4. [Soal 1 – Tebak Output (try, catch, finally)](#soal-1--tebak-output-try-catch-finally)
5. [Soal 2 – Identifikasi Jenis Exception](#soal-2--identifikasi-jenis-exception)
6. [Soal 3 – Cari dan Perbaiki Bug (Debugging)](#soal-3--cari-dan-perbaiki-bug-debugging)
7. [Soal 4 – Penggunaan throw dan throws](#soal-4--penggunaan-throw-dan-throws)
8. [Soal 5 – Multi-catch + Loop + finally](#soal-5--multi-catch--loop--finally)
9. [Kesimpulan](#kesimpulan)

---

## Deskripsi Singkat

Repositori ini berisi kode program dan penjelasan dari praktikum **Exception Handling** pada bahasa pemrograman Java. Praktikum terdiri dari lima soal yang mencakup penggunaan `try`, `catch`, `finally`, `throw`, `throws`, identifikasi jenis exception, debugging, serta penanganan beberapa exception sekaligus di dalam loop.

## Konsep Dasar

| Konsep | Penjelasan |
|---|---|
| `try` | Blok berisi kode yang berpotensi menimbulkan exception. |
| `catch` | Blok yang menangkap dan menangani exception dari blok `try`. |
| `finally` | Blok yang **selalu** dijalankan, baik terjadi exception maupun tidak. Biasanya dipakai untuk menutup resource (misalnya `Scanner`). |
| `throw` | Perintah untuk melempar exception secara manual. |
| `throws` | Deklarasi pada method bahwa method tersebut dapat melempar exception tertentu ke pemanggilnya. |
| Checked exception | Exception yang wajib ditangani atau dideklarasikan (contoh: `Exception`). |
| Unchecked exception | Exception yang terjadi saat runtime dan tidak wajib dideklarasikan (contoh: `ArithmeticException`, `NullPointerException`). |

**Aturan urutan `catch`:** exception yang lebih **spesifik** harus ditulis **di atas**, exception yang lebih **umum** (misalnya `Exception`) di **bawah**.

## Struktur File

```
PBO/
└── Pertemuan11/
    ├── soal1.java
    ├── soal3.java
    ├── soal4.java
    └── soal5.java
```
> Soal 2 hanya berupa identifikasi exception, sehingga tidak memiliki file program tersendiri.

---

## Soal 1 – Tebak Output (try, catch, finally)
```java
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
}
```

### Jawaban

```java
package Pertemuan11;

public class soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
}
```

### Output

```
A
C
D
E
```

### Penjelasan

Baris `"B"` **tidak tercetak**, karena:

1. `System.out.println("A")` dijalankan normal, sehingga tercetak `A`.
2. `angka[3]` mengakses indeks ke-3, padahal array hanya memiliki indeks 0, 1, dan 2 (panjang 3). Hal ini memicu `ArrayIndexOutOfBoundsException`.
3. Begitu exception dilempar, eksekusi di dalam blok `try` langsung berhenti dan melompat ke blok `catch` yang cocok. Karena itu, `println("B")` tidak pernah dieksekusi.
4. Blok `catch` menangkap exception tersebut dan mencetak `C`.
5. Blok `finally` selalu dijalankan, sehingga `D` tercetak.
6. Karena exception sudah ditangani, program berlanjut normal ke baris setelah `try-catch-finally`, yaitu mencetak `E`.

---

## Soal 2 – Identifikasi Jenis Exception
Sebutkan nama class Exception di Java yang akan muncul pada masing-masing potongan kode berikut:

1. `int hasil = 15 / 0;`
2. `String nama = null; System.out.println(nama.length());`
3. `int nilai = Integer.parseInt("sepuluh");`
4. `int[] data = {1, 2}; System.out.println(data[5]);`

### Jawaban

| No | Kode | Exception | Penjelasan |
|---|---|---|---|
| 1 | `int hasil = 15 / 0;` | `ArithmeticException` | Pesan: `/ by zero`. Pembagian bilangan bulat dengan nol tidak didefinisikan di Java. |
| 2 | `String nama = null;`<br>`System.out.println(nama.length());` | `NullPointerException` | Variabel `nama` tidak menunjuk ke objek apa pun, sehingga pemanggilan `length()` gagal. |
| 3 | `int nilai = Integer.parseInt("sepuluh");` | `NumberFormatException` | String `"sepuluh"` tidak dapat dikonversi menjadi angka. Class ini turunan dari `IllegalArgumentException`. |
| 4 | `int[] data = {1, 2};`<br>`System.out.println(data[5]);` | `ArrayIndexOutOfBoundsException` | Array hanya memiliki indeks 0 dan 1, sedangkan kode mengakses indeks 5. |

---

## Soal 3 – Cari dan Perbaiki Bug (Debugging)
Kode di bawah ini bermaksud meminta input umur berupa angka secara berulang sampai valid. Namun terdapat 2 kesalahan pada kode tersebut. Temukan keduanya, jelaskan penyebabnya, lalu tulis versi perbaikannya.
```java
Scanner sc = new Scanner(System.in);
while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
    }
}
```java


### Kode (setelah diperbaiki)

```java
package Pertemuan11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
                sc.nextLine();
            }
        }
        sc.close();
    }
}
```

### Output

```
Masukkan umur: dua puluh
Harus berupa angka!
Masukkan umur: 20
Umur: 20
```

### Bug yang ditemukan

**1. Urutan `catch` salah (compile error)**
`InputMismatchException` adalah turunan dari `Exception`. Jika `catch (Exception e)` ditaruh lebih dulu, ia sudah menangkap semua jenis exception sehingga `catch (InputMismatchException e)` di bawahnya tidak pernah tercapai. Java menolaknya saat kompilasi dengan pesan *"exception InputMismatchException has already been caught"*.
**Perbaikan:** letakkan `catch` yang spesifik di atas, yang umum di bawah.

**2. Input yang salah tidak dibuang dari buffer (infinite loop)**
Saat `sc.nextInt()` gagal karena input bukan angka (misalnya `"abc"`), token tersebut tidak dikonsumsi oleh `Scanner` dan tetap berada di buffer. Pada iterasi berikutnya `nextInt()` membaca token yang sama lagi, gagal lagi, dan seterusnya, sehingga loop berjalan tanpa henti.
**Perbaikan:** panggil `sc.nextLine()` di dalam `catch` untuk membuang sisa input yang salah.

---

## Soal 4 – Penggunaan throw dan throws

### Kode

```java
package Pertemuan11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Masukkan saldo awal: ");
            int saldo = sc.nextInt();

            System.out.print("Masukkan jumlah penarikan: ");
            int jumlah = sc.nextInt();

            tarikSaldo(saldo, jumlah);
        } catch (InputMismatchException e) {
            System.out.println("Error: input harus berupa angka!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
```

### Output

**Kasus 1 – saldo tidak cukup**
```
Masukkan saldo awal: 50000
Masukkan jumlah penarikan: 100000
Error: Saldo tidak mencukupi
```

**Kasus 2 – jumlah penarikan 0**
```
Masukkan saldo awal: 50000
Masukkan jumlah penarikan: 0
Error: Jumlah penarikan harus lebih dari 0
```

**Kasus 3 – penarikan berhasil**
```
Masukkan saldo awal: 50000
Masukkan jumlah penarikan: 20000
Penarikan berhasil. Sisa saldo: 30000
```

### Penjelasan (Kasus 1)

Pesan sukses `"Penarikan berhasil..."` **tidak tercetak**. Alurnya:

1. Program meminta dua input: `saldo = 50000` dan `jumlah = 100000`, lalu memanggil `tarikSaldo(50000, 100000)` di dalam blok `try`.
2. Kondisi pertama `jumlah <= 0` diperiksa. `100000 <= 0` salah, sehingga lanjut ke kondisi berikutnya.
3. Kondisi kedua `jumlah > saldo` diperiksa. `100000 > 50000` benar, sehingga `throw new Exception("Saldo tidak mencukupi")` dieksekusi.
4. Perintah `throw` menghentikan method seketika, sehingga `println("Penarikan berhasil...")` tidak pernah dijalankan.
5. Karena method dideklarasikan dengan `throws Exception`, exception diteruskan ke pemanggilnya, yaitu `main()`. Deklarasi ini **wajib** karena `Exception` termasuk *checked exception*.
6. Blok `catch (Exception e)` di `main()` menangkap exception itu dan mencetak `"Error: " + e.getMessage()`. Method `getMessage()` mengembalikan teks yang ditulis saat exception dibuat, yaitu `Saldo tidak mencukupi`.
7. Blok `finally` menutup `Scanner`, lalu program selesai.

---

## Soal 5 – Multi-catch + Loop + finally

### Kode

```java
package Pertemuan11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();
                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil " + a + " / " + b + " = " + hasil);
                break; // pembagian berhasil, keluar dari loop
            } catch (InputMismatchException e) {
                System.out.println("Error: input harus berupa bilangan bulat!");
                sc.nextLine(); // buang input yang salah dari buffer
            } catch (ArithmeticException e) {
                System.out.println("Error: pembagi (b) tidak boleh 0!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```

### Output

```
Masukkan bilangan a: abc
Error: input harus berupa bilangan bulat!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 5
Hasil 10 / 5 = 2
--- Proses pengecekan selesai ---
```

### Penjelasan

Pesan `finally` tercetak pada **semua** percobaan, termasuk yang berhasil.

- **Percobaan 1 – input `abc`:** `nextInt()` tidak bisa membaca teks sebagai bilangan bulat sehingga melempar `InputMismatchException`. Blok `catch` mencetak pesan error, lalu `sc.nextLine()` membuang input salah dari buffer. Tanpa langkah ini loop tidak akan pernah berhenti. Blok `finally` mencetak pesan penutup, dan karena `break` belum dieksekusi, `while (true)` mengulang dari awal.
- **Percobaan 2 – `a = 10`, `b = 0`:** operasi `10 / 0` pada bilangan bulat melempar `ArithmeticException`. Blok `catch (ArithmeticException e)` mencetak pesan bahwa pembagi tidak boleh 0. Blok `finally` kembali mencetak pesan penutup, lalu loop mengulang.
- **Percobaan 3 – `a = 10`, `b = 2`:** pembagian berhasil dan hasilnya dicetak, lalu `break` dieksekusi untuk keluar dari loop. Meskipun `break` sudah dieksekusi, blok `finally` **tetap dijalankan** sebelum loop benar-benar berakhir.

Setelah keluar dari loop, `sc.close()` menutup `Scanner` dan program selesai.

---

## Kesimpulan

1. `try-catch` memungkinkan program tetap berjalan meskipun terjadi kesalahan saat runtime.
2. `finally` selalu dijalankan, bahkan ketika ada `break` atau `return`, sehingga cocok untuk membersihkan resource.
3. Urutan `catch` harus dari yang paling spesifik ke yang paling umum.
4. Saat membaca input dengan `Scanner`, input yang salah harus dibuang dengan `nextLine()` agar tidak terjadi infinite loop.
5. `throw` digunakan untuk melempar exception, sedangkan `throws` untuk mendeklarasikan bahwa method dapat melempar exception (wajib untuk *checked exception*).

```
