# Inheritance
Inheritance (pewarisan) merupakan salah satu konsep dalam Pemrograman Berorientasi Objek (PBO) yang memungkinkan suatu class mewarisi atribut dan method dari class lain. Dengan Inheritance, class baru dapat menggunakan fungsi atau data yang sudah tersedia pada class induk tanpa harus menuliskannya kembali.

Dalam Java, Inheritance menggunakan keyword `extends` untuk menghubungkan class anak dengan class induk. Class yang diwarisi disebut parent class atau superclass, sedangkan class yang menerima pewarisan disebut child class atau subclass.
### 1. Parent Class
Parent Class merupakan class induk yang berisi atribut dan method yang dapat diwariskan kepada class lain. Class ini menjadi dasar bagi class anak untuk menggunakan atau mengembangkan fungsi yang sudah tersedia.

### 2. Child Class
Child Class merupakan class yang mewarisi atribut dan method dari parent class. Child class dapat menggunakan fitur yang diwariskan serta menambahkan atribut atau method baru sesuai kebutuhan.

### 3. Keyword `extends`
Keyword `extends` digunakan untuk menunjukkan bahwa suatu class mewarisi class lainnya. Dengan keyword ini, child class dapat menggunakan fitur yang tersedia pada parent class, selama fitur tersebut dapat diakses oleh child class.

### Contoh Inheritance
```java
class Hewan {
    void makan() {
        System.out.println("Hewan sedang makan");
    }
}

class Kucing extends Hewan {
    void suara() {
        System.out.println("Meong");
    }
}
```

Pada contoh tersebut, class `Hewan` merupakan parent class, sedangkan class `Kucing` merupakan child class yang mewarisi class `Hewan` menggunakan keyword `extends`.

### Contoh Pemanggilan
```java
public class Main {
    public static void main(String[] args) {
        Kucing kucing = new Kucing();

        kucing.makan();
        kucing.suara();
    }
}
```

Output:
```text
Hewan sedang makan
Meong
```
Pada program tersebut, objek `kucing` dapat menjalankan method `makan()` yang diwarisi dari class `Hewan` dan method `suara()` yang dimiliki oleh class `Kucing` sendiri.
