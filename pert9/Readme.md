# Pertemuan 9 - Inheritance

## Materi
Inheritance (Basic & Detail)

## Live Coding Project
**Sistem Rental Mobil**

Pada pertemuan ini, project Sistem Rental Mobil dikembangkan dengan menerapkan konsep Inheritance atau pewarisan untuk menghubungkan beberapa class agar dapat menggunakan kembali fitur dari class induk.

## Implementasi Materi

Penerapan Inheritance dilakukan dengan menggunakan jenis **Hierarchical Inheritance**, yaitu satu superclass yang diwarisi oleh beberapa subclass.

Bagian yang diimplementasikan meliputi:

1. **Superclass (Class Induk)**

   Menjadikan class `daftarMobil` sebagai superclass yang memiliki fitur untuk digunakan oleh class turunannya.

2. **Subclass (Class Anak)**

   Menjadikan class `rental` dan `kembali` sebagai subclass yang mewarisi class `daftarMobil`.

3. **Penerapan Hierarchical Inheritance**

   Menerapkan pewarisan dari satu superclass, yaitu `daftarMobil`, kepada dua subclass, yaitu `rental` dan `kembali`.

## Perubahan pada Program

Setelah dikembangkan, class `rental` dan `kembali` dapat mewarisi fitur dari class `daftarMobil`. Dengan demikian, kedua subclass dapat menggunakan fitur yang tersedia pada superclass tanpa harus menuliskan ulang seluruh bagian yang diwariskan.
