# Latihan Pertemuan 11
## Soal 1 — Tebak Output

**Output:**
A
C
D
E
**Penjelasan:**
Si `"B"` nggak ikut kecetak. Soalnya array `angka` isinya cuma 3 (indeks 0, 1, 2), tapi di kode malah minta `angka[3]` yang jelas nggak ada. Jadi Java langsung ngasih error `ArrayIndexOutOfBoundsException`. Begitu error muncul, program langsung lompat ke `catch` dan sisa kode di dalam `try` dilewatin, makanya `"B"` nggak sempat kecetak.

Urutannya gini:
1. Cetak `A`, karena belum ada error.
2. Pas sampai `angka[3]`, error. `B` jadi kelewat.
3. Masuk `catch`, cetak `C`.
4. `finally` itu selalu jalan, mau ada error atau nggak, jadi cetak `D`.
5. Program lanjut kayak biasa, cetak `E`.

## Soal 2 — Jenis Exception

**1. `int hasil = 15 / 0;`**
Exception: `ArithmeticException`
Soalnya bilangan bulat nggak boleh dibagi 0.

**2. `String nama = null; System.out.println(nama.length());`**
Exception: `NullPointerException`
Soalnya `nama` isinya `null` (kosong), tapi malah dipanggil `.length()`.

**3. `int nilai = Integer.parseInt("sepuluh");`**
Exception: `NumberFormatException`
Soalnya tulisan "sepuluh" nggak bisa diubah jadi angka. Kalau `"10"` baru bisa.

**4. `int[] data = {1, 2}; System.out.println(data[5]);`**
Exception: `ArrayIndexOutOfBoundsException`
Soalnya array cuma punya indeks 0 dan 1, jadi indeks 5 nggak ada.

## Soal 3 — Cari dan Perbaiki Bug

**Kesalahan 1: urutan `catch` kebalik.**
`Exception` itu kayak "induknya" semua exception, jadi bisa nangkep apa aja, termasuk `InputMismatchException`. Kalau `catch (Exception e)` ditaruh paling atas, `catch (InputMismatchException e)` di bawahnya jadi nggak pernah kepakai, dan Java bakal error pas di-compile. Jadi aturannya: `catch` yang spesifik taruh duluan, yang umum taruh di bawah.

**Kesalahan 2: input yang salah nggak dibuang, jadi loop-nya nggak berhenti.**
Misalnya user ngetik `abc`. `nextInt()` gagal, tapi tulisan `abc` masih nyangkut di Scanner. Pas loop ngulang, `nextInt()` baca `abc` lagi, error lagi, gitu terus sampai nggak ada habisnya (infinite loop). Solusinya, tambahin `sc.next()` di dalam `catch` buat buang input yang salah tadi.

**Catatan:** jangan lupa tambahin `import java.util.Scanner;` sama `import java.util.InputMismatchException;` di paling atas.

**Output setelah diperbaiki (contoh):**

```
Masukkan umur: abc
Harus berupa angka!
Masukkan umur: 20
Umur: 2

## Soal 4: Throw & Throws

**Output:**
Error: Saldo tidak mencukupi

Penjelasan:
- `throw` dipakai buat ngelempar error sendiri. Di sini dipakai kalau jumlah penarikan nggak valid.
- `throws Exception` ditulis di samping nama method, fungsinya kayak peringatan kalau method ini bisa ngelempar error. Jadi siapa pun yang manggil method ini harus pakai `try-catch`.
- `e.getMessage()` dipakai buat ngambil pesan error yang tadi udah kita tulis.

Di contoh ini saldonya cuma 50.000 tapi mau narik 100.000, jadi kena kondisi `jumlah > saldo` dan munculah pesan "Saldo tidak mencukupi".

## Soal 5 — Multi-catch + Loop + `finally`

**Output (contoh):**
Masukkan bilangan a: abc
Input harus berupa bilangan bulat!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Pembagi (b) tidak boleh 0!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 2
Hasil 10 / 2 = 5
--- Proses pengecekan selesai ---

**Penjelasan:**
- `InputMismatchException`: kena kalau user ngetik bukan angka (misalnya huruf). Habis itu `sc.next()` buang input yang salah biar nggak looping terus.
- `ArithmeticException`: kena kalau `b` diisi `0`, soalnya nggak boleh ada pembagian sama nol.
- `while (true)`: bikin program minta input terus sampai berhasil. Kalau udah berhasil, `break` dipakai buat keluar dari loop.
- `finally`: selalu jalan di setiap percobaan, mau berhasil atau gagal. Bahkan pas `break` dijalanin, `finally` tetap jalan dulu baru keluar dari loop.
