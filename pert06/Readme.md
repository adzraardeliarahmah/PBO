# Pertemuan 6 - Encapsulation

## Materi
Encapsulation

## Live Coding Project
**Sistem Rental Mobil**

Pada pertemuan ini, project Sistem Rental Mobil sudah di implementasikan menerapkan konsep Encapsulation untuk mengatur akses terhadap atribut dan data pada setiap class.

## Implementasi Materi

Penerapan Encapsulation dilakukan dengan menggunakan access modifier `private`, serta method getter dan setter untuk mengakses dan mengubah nilai atribut.

Bagian yang diimplementasikan meliputi:

1. **Private Attribute**

   Mengubah atribut pada class `mobil`, seperti `merk`, `nama`, `harga`, `tersedia`, dan `asuransi` menjadi `private` agar tidak dapat diakses secara langsung dari luar class.

2. **Constructor**

   Menambahkan constructor pada class `mobil` untuk memberikan nilai awal pada atribut ketika objek mobil dibuat.

3. **Getter**

   Membuat method getter seperti `getMerk()`, `getNama()`, `getHarga()`, `getTersedia()`, dan `getAsuransi()` untuk mengambil nilai atribut yang bersifat private.

4. **Setter**

   Membuat method setter seperti `setTersedia()` dan `setAsuransi()` untuk mengubah nilai atribut melalui method yang telah disediakan.

5. **Penerapan pada Class Rental dan Kembali**

   Menggunakan getter dan setter dari class `mobil` dalam proses penyewaan dan pengembalian mobil, termasuk untuk memeriksa serta mengubah status ketersediaan mobil.

## Perubahan pada Program

Sebelum menerapkan Encapsulation, data dan proses program masih dikelola dalam struktur coding yang lebih sederhana.

Setelah dikembangkan, atribut pada class `mobil` dibuat private dan akses terhadap atribut tersebut dilakukan melalui getter dan setter. Program juga dibagi ke dalam beberapa class, yaitu `mobil`, `rental`, `kembali`, dan `sistem`, sehingga setiap class memiliki fungsi masing-masing dalam menjalankan sistem rental mobil.
