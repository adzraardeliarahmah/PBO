# Pertemuan 8 - Quiz Inheritance

## Materi

Inheritance (Basic)

## Live Coding Quiz

**Quiz Inheritance**

Pada pertemuan ini, live coding dilakukan dengan mengerjakan beberapa soal quiz yang terdapat pada PPT materi Inheritance menggunakan bahasa pemrograman Java.

## Implementasi Materi

Pengerjaan quiz berfokus pada penerapan konsep Inheritance atau pewarisan class. Terdapat tiga latihan yang dikerjakan, yaitu:

1. **Quiz 1 - Employee (Multilevel Inheritance)**

   Menerapkan pewarisan class secara bertingkat. Class `Employee` menjadi superclass yang memiliki atribut nama dan gaji serta method `print_data()`. Selanjutnya, class `Departemen` mewarisi class `Employee`, kemudian class `Lama` mewarisi class `Departemen`.

   Dengan demikian, objek dari class `Lama` dapat menggunakan method dari ketiga class tersebut.

2. **Quiz 2 - Fruits (Hierarchical Inheritance)**

   Menerapkan pewarisan dari satu superclass ke beberapa subclass. Class `fruitz` menjadi superclass yang memiliki atribut nama dan method `tampilkan()`.

   Class `DURIAN` dan `DUKU` menjadi subclass yang mewarisi class `fruitz`. Masing-masing subclass memiliki atribut harga dan stok serta method untuk menampilkan detail buah.

3. **Quiz 3 - Person (Hierarchical Inheritance)**

   Menerapkan konsep Hierarchical Inheritance dengan class `Prs` sebagai superclass yang memiliki atribut nama dan umur serta method `tampilkanData()`.

   Class `COACH` dan `Member` menjadi subclass yang mewarisi class `Prs`. Masing-masing subclass memiliki atribut dan method tambahan untuk menampilkan informasi jadwal coach dan level kursus member.
