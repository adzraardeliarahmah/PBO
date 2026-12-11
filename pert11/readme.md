# Latihan Pertemuan 11 - Exception Handling

## Soal 1 - Tebak Output (try, catch, finally)

### Output Program

PS C:\Users\Adzra\SMSTR 3\kodingan\PBO>  & 'c:\Users\Adzra\.vscode\extensions\redhat.java-1.59.0-win32-x64\jre\25.0.5.1-win32-x86_64\bin\java.exe' '-XX:+ShowCodeDetailsInExceptionMessages' '-cp' 'C:\Users\Adzra\AppData\Roaming\Code\User\workspaceStorage\b08f4a159d3eaa4d8e11711bd4f07055\redhat.java\jdt_ws\PBO_679a716a\bin' 'pert11.soal1$Soal1' 
```text
A
C
D
E
```

PS C:\Users\Adzra\SMSTR 3\kodingan\PBO> 

### Penjelasan

1. **A** ditampilkan karena perintah pertama di dalam blok try berhasil dijalankan.
2. **C** ditampilkan karena terjadi ArrayIndexOutOfBoundsException saat program mengakses angka[3]. Array hanya memiliki indeks 0, 1, dan 2.
3. **D** ditampilkan karena blok finally tetap dijalankan meskipun terjadi exception.
4. **E** ditampilkan karena program melanjutkan perintah setelah blok try-catch-finally selesai.

Berdasarkan hasil output baris B tidak ikut tercetak karena terjadi exception saat program menjalankan angka[3]. Ketika exception terjadi, eksekusi di dalam blok try langsung dihentikan dan dialihkan ke blok catch. Oleh karena itu, perintah untuk menampilkan B tidak sempat dijalankan.

Program menggunakan try untuk menjalankan perintah yang berpotensi mengalami error, catch untuk menangani exception, dan finally untuk menjalankan perintah yang tetap dilakukan meskipun terjadi exception.

## Soal 2 - Identifikasi Jenis Exception


### 1.
```java
int hasil = 15 / 0;
```

**Nama Class Exception:** ArithmeticException

**Penjelasan:** Terjadi karena program melakukan pembagian bilangan bulat dengan nol.

### 2.
```java
String nama = null;
System.out.println(nama.length());
```

**Nama Class Exception:** NullPointerException

**Penjelasan:** Terjadi karena variabel nama bernilai null, tetapi program mencoba memanggil method length().

### 3.
```java
int nilai = Integer.parseInt("sepuluh");
```

**Nama Class Exception:** NumberFormatException

**Penjelasan:** Terjadi karena program mencoba mengubah teks "sepuluh" menjadi bilangan integer, padahal teks tersebut bukan angka.

### 4.
```java
int[] data = {1, 2};
System.out.println(data[5]);
```

**Nama Class Exception:** ArrayIndexOutOfBoundsException

**Penjelasan:** Terjadi karena program mencoba mengakses indeks ke-5, sedangkan array hanya memiliki indeks 0 dan 1.

Setiap kesalahan pada program Java memiliki jenis exception yang berbeda. Dengan mengetahui nama class Exception, programmer dapat mengenali kesalahan yang terjadi pada program.

## Soal 3 - Cari dan Perbaiki Bug (Debugging)

### Identifikasi 2 Kesalahan dan Penyebabnya

**1. Urutan blok catch tidak tepat**

Pada kode awal, `catch (Exception e)` ditulis sebelum `catch (InputMismatchException e)`.

Penyebab: `Exception` merupakan class induk dari `InputMismatchException`. Jika class induk ditulis terlebih dahulu, maka `catch` yang lebih spesifik tidak dapat dijalankan karena exception sudah ditangani oleh class induknya.

**2. Tidak ada perintah untuk membersihkan input yang salah**

Pada bagian `catch (InputMismatchException e)`, tidak terdapat perintah untuk membuang input yang tidak sesuai.

Penyebab: Ketika pengguna memasukkan huruf, Scanner tidak dapat membacanya menggunakan `nextInt()`. Input yang salah masih tertinggal sehingga ketika perulangan berjalan kembali, Scanner akan membaca input yang sama dan menyebabkan error berulang.

### Kode Setelah Diperbaiki

```java
package pert11;
import java.util.Scanner;
import java.util.InputMismatchException;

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
                sc.next();
            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
            }
        }

        sc.close();
    }
}
```

### Contoh Output

```text
Masukkan umur: dua
Harus berupa angka!
Masukkan umur: 2
Umur: 2
```

## Soal 4 - Penggunaan throw dan throws

### Output : 
```
Penarikan gagal: Saldo tidak mencukupi
```

### Penjelasan

Program memiliki method `tarikSaldo()` yang menerima dua parameter, yaitu `saldo` dan `jumlah`. Method tersebut menggunakan `throws Exception` untuk menyatakan bahwa method dapat menghasilkan exception.

Di dalam method terdapat dua kondisi pengecekan:
1. Jika `jumlah` kurang dari atau sama dengan 0, program melempar exception dengan pesan `"Jumlah penarikan harus lebih dari 0"`.
2. Jika `jumlah` lebih besar dari `saldo`, program melempar exception dengan pesan `"Saldo tidak mencukupi"`.

Jika kedua kondisi tersebut tidak terpenuhi, program menampilkan pesan penarikan berhasil beserta sisa saldo.

Pada method `main()`, pemanggilan `tarikSaldo(50000, 100000)` dilakukan di dalam blok `try`. Jika terjadi exception, blok `catch` akan menangkapnya dan `e.getMessage()` digunakan untuk menampilkan pesan kesalahan.


Program menggunakan `throw` untuk melempar exception ketika jumlah penarikan tidak sesuai ketentuan, sedangkan `throws` digunakan untuk menyatakan kemungkinan terjadinya exception pada method. Exception tersebut kemudian ditangani menggunakan `try-catch`.

## Soal 5 - Praktik Ngoding (Multi-catch + Loop + finally)

### Output Program :
```
Masukkan bilangan a: seratus
Input harus berupa angka!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 20
Masukkan bilangan b: 0
Bilangan b tidak boleh 0!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 100
Masukkan bilangan b: 5
Hasil pembagian: 20
--- Proses pengecekan selesai ---
```

### Penjelasan 
1. **while (true)** digunakan agar program terus mengulang proses input sampai pembagian berhasil.
2. **try** digunakan untuk menjalankan proses pembagian yang berpotensi menghasilkan exception.
3. **InputMismatchException** menangani kesalahan jika pengguna memasukkan input selain angka. sc.next() digunakan untuk membuang input yang salah agar tidak dibaca berulang kali.
4. **ArithmeticException** menangani kesalahan jika bilangan b bernilai 0.
5. **finally** digunakan untuk menampilkan pesan "--- Proses pengecekan selesai ---" pada setiap percobaan, baik terjadi exception maupun tidak.
6. **break** digunakan untuk menghentikan perulangan ketika pembagian berhasil.