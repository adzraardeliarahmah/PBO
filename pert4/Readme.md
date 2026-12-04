# Pertemuan 4 - Function and Parameter

## Materi
Function and Parameter

## Live Coding Project
**Sistem Rental Mobil**

Pada pertemuan ini, project Sistem Rental Mobil dikembangkan dengan menerapkan materi Function dan Parameter.

## Implementasi Materi

Penambahan function `hitungTotal()` digunakan untuk menghitung total biaya penyewaan mobil berdasarkan harga sewa dan lama penyewaan.

## Perubahan pada Program

Pada source code sebelum Pertemuan 4, program Sistem Rental Mobil telah menerapkan materi tipe data, variabel, assignment, ekspresi, dan control statement dari 
pertemuan sebelumnya. Tipe data String digunakan untuk menyimpan informasi merek dan 
nama mobil, double untuk menyimpan harga sewa, serta boolean untuk menyimpan status 
ketersediaan mobil. Input pengguna dilakukan menggunakan Scanner, sedangkan if-else dan 
switch-case digunakan untuk menentukan pilihan menu, menampilkan daftar mobil, dan 
memproses penyewaan. Ekspresi perkalian digunakan untuk menghitung total biaya 
berdasarkan harga sewa dan lama penyewaan.

Pada source code setelah Pertemuan 4, program dikembangkan dengan menambahkan 
function `hitungTotal()` untuk menghitung total biaya penyewaan mobil. Function ini 
menerima parameter `harga` dan `lamaSewa`, kemudian mengembalikan hasil perkalian 
keduanya menggunakan `return`. Sebelumnya, perhitungan dilakukan secara langsung 
menggunakan ekspresi `sewa * harga1` untuk Toyota Avanza dan `sewa * harga2` untuk 
Honda Brio. Setelah penambahan function, perhitungan dilakukan melalui pemanggilan 
`hitungTotal(harga1, sewa)` atau `hitungTotal(harga2, sewa)`, sehingga satu function dapat 
digunakan untuk menghitung biaya kedua mobil dan membuat kode lebih terstruktur.

