# Pertemuan 10 - Polymorphism

## Materi

Polymorphism

## Live Coding Quiz

**Program Informasi Hewan**

Pada pertemuan ini, program dikembangkan dengan menerapkan konsep Polymorphism atau banyak bentuk pada Java. Program menggunakan beberapa class hewan yang memiliki method sama, tetapi dapat menghasilkan output yang berbeda sesuai implementasi masing-masing subclass.

## Implementasi Materi

Penerapan Polymorphism dilakukan dengan menggunakan konsep **Method Overriding**, yaitu mendefinisikan kembali method dari superclass pada subclass.

Bagian yang diimplementasikan meliputi:

1. **Superclass (Class Induk)**

   Menggunakan class `hewan` sebagai superclass yang memiliki atribut nama dan jumlah kaki, serta method `banyakKaki()` dan `punyaSayap()`.

2. **Subclass (Class Anak)**

   Menggunakan class `kucing`, `anjing`, `ayam`, `kelinci`, dan `bebek` sebagai subclass yang mewarisi class `hewan`.

3. **Method Overriding**

   Menggunakan `@Override` untuk menyesuaikan method `banyakKaki()` pada masing-masing subclass.

4. **Penerapan Polymorphism**

   Menggunakan referensi bertipe `hewan` untuk menampung objek dari berbagai subclass, sehingga method yang dipanggil dapat menyesuaikan dengan objek yang digunakan.

## Perubahan pada Program

Setelah dikembangkan, program dapat menerima input nama hewan dan jumlah kaki menggunakan Scanner. Informasi hewan kemudian ditampilkan berdasarkan kelompok jumlah kaki, yaitu hewan berkaki 4 dan hewan berkaki 2.

Selain itu, program juga menampilkan informasi sayap pada ayam dan bebek menggunakan method `punyaSayap()`.
