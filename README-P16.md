# Sistem Manajemen Perpustakaan (PBO16)

Aplikasi manajemen perpustakaan berbasis Java yang dioperasikan melalui konsol. Aplikasi ini ditujukan untuk mengelola data buku, anggota, peminjaman, dan pengembalian buku.

Selain pengelolaan perpustakaan, sistem juga menerapkan kebijakan denda yang berbeda berdasarkan jenis anggota. Dengan begitu, sistem dapat menggunakan metode perhitungan denda yang berbeda tanpa harus menggabungkan seluruh logika perhitungan ke dalam satu class.

## 1. Requirements

- **JDK:** JDK 16 atau lebih baru karena project menggunakan Java record.
- **IDE (opsional):** IntelliJ IDEA, Eclipse, NetBeans, atau VS Code.
- **Terminal / PowerShell:** Untuk kompilasi dan menjalankan aplikasi.

## 2. Cara Menjalankan

### Opsi A: Terminal / PowerShell

Pastikan terminal berada di direktori utama project `PBO16`, yang memiliki folder `src`.

1. Masuk ke direktori source:

   ```powershell
   cd src
   ```

2. Kompilasi seluruh file Java ke folder `out`:

   ```powershell
   javac -d out (Get-ChildItem -Recurse -Filter *.java | ForEach-Object FullName)
   ```

3. Jalankan class utama:

   ```powershell
   java -cp out P16_Project.Main
   ```

Jika berhasil, menu utama akan tampil di terminal. Ikuti pilihan yang tersedia.

### Opsi B: IntelliJ IDEA

1. Buka folder root `PBO16` melalui menu **Open**.
2. Pastikan Project SDK menggunakan JDK 16 atau lebih baru.
3. Buka `src/P16_Project/Main.java`.
4. Jalankan method `main()` menggunakan tombol **Run**.

> Jika package atau lokasi `Main.java` berubah, sesuaikan nama class utama pada perintah menjalankan aplikasi.

## 3. Cara Menggunakan Aplikasi

Aplikasi dijalankan melalui menu konsol. Pilihan menu ditampilkan oleh `Main`, kemudian setiap pilihan menjalankan aksi yang dipasangkan pada `MenuItem`.

Alur umum penggunaan:

1. Jalankan aplikasi dan lihat menu utama.
2. Gunakan menu pengelolaan buku untuk menambahkan atau melihat data buku.
3. Gunakan menu anggota untuk mendaftarkan atau melihat anggota.
4. Pilih menu peminjaman untuk membuat transaksi peminjaman.
5. Pilih menu pengembalian untuk memproses pengembalian buku.
6. Lihat informasi transaksi untuk memeriksa status peminjaman dan denda.

Nama dan urutan menu mengikuti implementasi pada `Main.java`.

## 4. Menambahkan Object Secara Manual

Object juga dapat dibuat secara langsung dari kode Java. Cara ini berguna untuk menyiapkan data awal atau melakukan pengujian tanpa memasukkan data satu per satu melalui menu.

Berikut gambaran alur penambahan object melalui `Admin`:

```java
// Contoh konseptual. Sesuaikan constructor, getter, dan parameter
// dengan deklarasi aktual pada source code P16.
Library library = new Library();
Admin admin = /* memperoleh Admin sesuai implementasi project */;

// Contoh operasi penambahan:
admin.addBook("Clean Code", "Robert C. Martin");
admin.addMember("Budi");
```

Jika object `Admin` dibuat atau disediakan melalui cara lain oleh `Main`, gunakan cara tersebut. Signature method pada contoh perlu disesuaikan dengan source code aktual.

## 5. Kustomisasi Tanggal Peminjaman

P16 menyediakan method pada `Admin` untuk membuat transaksi dengan tanggal peminjaman yang ditentukan secara manual. Fitur ini berguna untuk membuat transaksi bertanggal lampau, terutama untuk menguji perhitungan denda tanpa harus menunggu tanggal berjalan berubah.

Tanggal dibuat menggunakan `LocalDate` dari package `java.time`:

```java
import java.time.LocalDate;

// Contoh tanggal peminjaman yang ditentukan secara manual.
LocalDate borrowDate = LocalDate.of(2026, 12, 1);

// Contoh pemanggilan method peminjaman dengan tanggal khusus.
// Sesuaikan urutan parameter dengan deklarasi method pada Admin.
admin.addLoan(bookId, memberId, borrowDate);
```

`LocalDate.of(tahun, bulan, hari)` membentuk tanggal tertentu. Pada contoh tersebut, transaksi dibuat seolah-olah peminjaman terjadi pada 1 Desember 2026.

Setelah transaksi dibuat, proses pengembalian dapat dilakukan melalui alur aplikasi. Sistem menggunakan tanggal transaksi, tanggal jatuh tempo, dan tanggal pengembalian untuk menentukan keterlambatan serta menghitung denda sesuai kebijakan anggota.

## 6. Kebijakan Perhitungan Denda

P16 memisahkan aturan perhitungan denda melalui interface `FinePolicy`. Pemilihan kebijakan ditangani oleh `FinePolicyController`, sedangkan setiap implementasi memiliki mekanisme perhitungan sendiri.

- **`FlatFinePolicy`:** menerapkan nominal denda tetap. Nominal tidak bertambah ataupun berkurang meskipun jumlah hari keterlambatan bertambah.
- **`WeeklyFinePolicy`:** menerapkan denda harian dengan nominal yang berkurang berdasarkan rasio tertentu setiap minggu.

Alur umumnya:

1. Sistem memperoleh informasi anggota dan keterlambatan transaksi.
2. `FinePolicyController` menentukan kebijakan yang sesuai berdasarkan tipe anggota dan jumlah hari keterlambatan.
3. Implementasi kebijakan terpilih melakukan perhitungan melalui interface `FinePolicy`.
4. Hasil perhitungan digunakan pada transaksi `Loan`.

Dengan pemisahan tersebut, aturan pemilihan kebijakan dan mekanisme perhitungan denda tidak perlu digabungkan ke dalam satu class.

## 7. Gambaran Umum Sistem

Program dijalankan melalui satu aplikasi konsol. Pengguna dapat memilih operasi yang tersedia pada menu untuk mengelola buku, anggota, peminjaman, dan pengembalian. Data serta operasi utama perpustakaan dikelola oleh `Library`, sedangkan `Admin` menjadi representasi pengguna yang menjalankan operasional perpustakaan.

Dalam proses peminjaman dan pengembalian, sistem juga memperhatikan tanggal transaksi dan jenis anggota. Apabila terjadi keterlambatan pengembalian, sistem menggunakan kebijakan denda yang dipilih oleh `FinePolicyController`. Perhitungan denda kemudian dilakukan oleh implementasi kebijakan yang sesuai.

### Class Diagram

![Deskripsi gambar](./PBO16.drawio.png)

Class diagram final dapat dilihat pada file diagram yang disertakan bersama project. Diagram tersebut menggambarkan hubungan pewarisan antara `User`, `Admin`, dan `Member`, serta hubungan antarclass yang terlibat dalam pengelolaan perpustakaan dan perhitungan denda.

## 8. Struktur Class dan Interface

Bagian ini menjelaskan tanggung jawab setiap class dan interface yang digunakan dalam project.

| No. | Class / Interface      | Responsibility                                                                                                                   |
| --: | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------- |
|   1 | `User`                 | Menjadi class parent yang menyimpan informasi umum user, baik `Admin` maupun `Member`.                                           |
|   2 | `Admin`                | Turunan dari class `User` yang bertanggung jawab menangani operasional sistem perpustakaan.                                      |
|   3 | `Member`               | Turunan dari class `User` yang merepresentasikan anggota perpustakaan biasa.                                                     |
|   4 | `Book`                 | Menyimpan informasi buku.                                                                                                        |
|   5 | `Library`              | Menjadi pusat penyimpanan dan pengelolaan data buku, anggota, peminjaman, pengembalian, serta aturan denda.                      |
|   6 | `Loan`                 | Menangani data transaksi peminjaman dan pengembalian buku, serta perhitungan denda pada transaksi.                               |
|   7 | `UserType`             | Enumerasi yang menentukan tipe `User`.                                                                                           |
|   8 | `FinePolicyController` | Mengatur pemilihan kebijakan denda berdasarkan jenis anggota dan jumlah hari keterlambatan.                                      |
|   9 | `IFinePolicy`          | Interface yang menyediakan kontrak perhitungan denda melalui method `calculateFine()`.                                           |
|  10 | `FlatFinePolicy`       | Implementasi kebijakan denda dengan nominal tetap.                                                                               |
|  11 | `WeeklyFinePolicy`     | Implementasi kebijakan denda dengan nominal yang berkurang setiap minggu, sedangkan pengenaan denda tetap dilakukan setiap hari. |
|  12 | `Main`                 | Menjadi titik awal aplikasi, menampilkan menu konsol, menerima input, dan menjalankan aksi yang dipilih.                         |
|  13 | `MenuItem`             | Record yang menyimpan label menu dan aksi `Runnable` yang dijalankan ketika menu dipilih.                                        |
|  14 | `TestLibrary`          | Menyediakan pengujian terhadap operasi dan perilaku pada sistem perpustakaan.                                                    |

## 9. Pengembangan dari Mini Project P15

P16 merupakan pengembangan dari mini project P15. Perubahan dilakukan pada struktur pengguna, variasi kebijakan denda, dan cara program dijalankan.

| Aspek                           | P15                                                                                                            | P16                                                                                                                                                                                                                                                                                                           |
| ------------------------------- | -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Struktur User                   | Menggunakan interface `User` yang menyediakan template method untuk pengguna.                                  | Menggunakan class `User` yang menyediakan field dan method umum sehingga class turunannya dapat menggunakan perilaku tersebut tanpa perlu menuliskan ulang implementasinya.                                                                                                                                   |
| Tipe User                       | Belum memiliki spesifikasi tipe atau role `User`.                                                              | Menerapkan `UserType` sebagai enumerasi untuk membedakan tipe pengguna. Pembedaan ini juga digunakan untuk menentukan variasi kebijakan denda. Anggota biasa menggunakan `WeeklyFinePolicy`, sedangkan anggota lama menggunakan `FlatFinePolicy`.                                                             |
| Kebijakan dan perhitungan denda | Menggunakan `DailyFinePolicy`, dengan denda yang dikenakan berdasarkan jumlah hari keterlambatan.              | `DailyFinePolicy` dikembangkan menjadi `WeeklyFinePolicy`, yaitu nominal denda berkurang sebesar rasio tertentu setiap minggu, tetapi denda tetap dikenakan setiap hari. Selain itu, ditambahkan `FlatFinePolicy`, yaitu nominal denda tidak bertambah ataupun berkurang meskipun keterlambatan semakin lama. |
| Fungsional program              | Penggunaan program masih terbatas karena kode perlu ditulis secara manual di `Main.java`, kemudian dieksekusi. | Program dilengkapi menu konsol sehingga beberapa operasi dapat dilakukan selama program berjalan dan aplikasi cukup dijalankan sekali. Pembuatan object dengan tanggal khusus masih dilakukan secara manual karena belum tersedia handler pada menu konsol.                                                   |
