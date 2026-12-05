# Polymorphism
Polymorphism (polimorfisme) merupakan salah satu konsep dalam Pemrograman Berorientasi Objek (PBO) yang memungkinkan suatu objek memiliki banyak bentuk. Dengan Polymorphism, method yang memiliki nama sama dapat memberikan perilaku atau hasil yang berbeda sesuai dengan objek yang menggunakannya.
Dalam Java, Polymorphism dapat diterapkan menggunakan konsep Method Overriding, yaitu ketika child class membuat ulang method yang sudah tersedia pada parent class dengan isi atau perilaku yang berbeda.

### 1. Parent Class
Parent Class merupakan class induk yang menyediakan atribut dan method dasar untuk diwariskan kepada class anak. Dalam contoh ini, class `Hewan` memiliki method `makan()` yang nantinya dapat digunakan dan diubah oleh class `Karnivora` dan `Herbivora`.

### 2. Child Class
Child Class merupakan class yang mewarisi parent class dan dapat memiliki perilaku yang berbeda. Pada contoh ini, class `Karnivora` dan `Herbivora` merupakan child class dari `Hewan`.
Kedua class tersebut memiliki method `makan()` yang sama, tetapi menghasilkan output yang berbeda sesuai dengan jenis makanannya.

### 3. Method Overriding
Method Overriding merupakan proses ketika child class mengubah atau mendefinisikan ulang method dari parent class. Dengan cara ini, setiap child class dapat memiliki implementasi method yang berbeda meskipun menggunakan nama method yang sama.
Dalam Java, annotation `@Override` digunakan untuk menandai bahwa suatu method merupakan hasil overriding dari parent class.

## Contoh Polymorphism
```java
class Hewan {
    void makan() {
        System.out.println("Hewan sedang makan");
    }
}

class Karnivora extends Hewan {
    @Override
    void makan() {
        System.out.println("Karnivora memakan daging");
    }
}

class Herbivora extends Hewan {
    @Override
    void makan() {
        System.out.println("Herbivora memakan tumbuhan");
    }
}
```

Pada contoh tersebut, class `Hewan` merupakan parent class yang memiliki method `makan()`. Class `Karnivora` dan `Herbivora` merupakan child class yang mewarisi class `Hewan`.
Kedua child class melakukan Method Overriding pada method `makan()`, sehingga menghasilkan perilaku yang berbeda. Karnivora menampilkan aktivitas memakan daging, sedangkan Herbivora menampilkan aktivitas memakan tumbuhan.

## Contoh Pemanggilan Polymorphism
```java
public class Main {
    public static void main(String[] args) {
        Hewan hewan1 = new Karnivora();
        Hewan hewan2 = new Herbivora();

        hewan1.makan();
        hewan2.makan();
    }
}
```

**Output:**
```text
Karnivora memakan daging
Herbivora memakan tumbuhan
```
Pada program tersebut, variabel `hewan1` dan `hewan2` menggunakan tipe data parent class `Hewan`, tetapi masing-masing menyimpan objek dari child class yang berbeda.
Ketika method `makan()` dipanggil, Java akan menjalankan method sesuai dengan jenis objek yang dibuat. Hal ini menunjukkan penerapan Polymorphism karena satu method yang sama dapat menghasilkan perilaku yang berbeda.
