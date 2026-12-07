# Character Manager – TP14

## Deskripsi Project

Character Manager merupakan aplikasi berbasis Java Swing yang digunakan untuk mengelola data karakter. Aplikasi ini dikembangkan dari project Character Manager AP18 dan AP19 dengan menambahkan fitur form input, validasi berlapis, serta pengelolaan daftar karakter.

Pada TP14, pengembangan difokuskan pada penerapan validasi di lapisan View dan Model agar data karakter tetap valid meskipun berasal dari sumber input yang berbeda.

## A. Form & Validasi

### Komponen Form

Aplikasi menggunakan beberapa komponen Java Swing:

- **JTextField**: Untuk memasukkan nama karakter.
- **JComboBox<CharacterType>**: Untuk memilih role karakter, yaitu WARRIOR, MAGE, ARCHER, dan HEALER.
- **JSpinner**: Untuk menentukan level karakter dengan rentang 1–99.
- **JButton**: Untuk menambahkan karakter ke dalam daftar.

### Validasi Nama

Validasi nama dilakukan secara berurutan:

1. **Kelengkapan**: Memastikan nama tidak kosong.
2. **Panjang**: Memastikan nama maksimal 20 karakter.
3. **Format**: Memastikan nama hanya berisi huruf dan satu spasi antar kata.
4. **Keunikan**: Memastikan nama belum digunakan oleh karakter lain.

Input nama dibersihkan menggunakan `trim()` sebelum diproses.

Pesan kesalahan ditampilkan secara inline di bawah tombol. Ketika terjadi kesalahan, field nama diberikan border merah dan fokus dikembalikan ke field tersebut. Border asli dipulihkan setelah kesalahan dibersihkan.

### Validasi Model

Class `Character` memiliki validasi untuk:
- Nama tidak boleh kosong.
- Role tidak boleh null.
- Level harus berada pada rentang 1–99.
- Karakter MAGE tidak boleh memiliki level lebih dari 60.

Validasi dilakukan menggunakan `IllegalArgumentException`.

Class `CharacterManager` memiliki method `isNameTaken()` untuk memeriksa nama duplikat serta membatasi jumlah karakter maksimal 20.

Tidak terdapat import `javax.swing` maupun `java.awt` pada package model.

## B. Aturan Validasi Tambahan

Dua aturan tambahan yang diterapkan:

**1. Nama maksimal 20 karakter dan tidak boleh memiliki spasi ganda**

Aturan ditempatkan di View karena berkaitan dengan format input yang dimasukkan pengguna. Dengan demikian, kesalahan dapat diketahui sebelum objek Character dibuat.

**2. Jumlah karakter maksimal 20**

Aturan ditempatkan di Model melalui `CharacterManager` karena batas jumlah karakter merupakan aturan pengelolaan data yang harus berlaku untuk semua sumber input, bukan hanya form.

### Mini-Challenge

Karakter dengan role MAGE tidak diperbolehkan memiliki level lebih dari 60.

Aturan ini ditempatkan di Model, tepatnya pada class `Character`, menggunakan `IllegalArgumentException`. Dengan demikian, karakter MAGE level 61 atau lebih akan ditolak meskipun dibuat tanpa melalui form.

## C. Tampilan Aplikasi

### 1. Error Nama Kosong

Masukkan screenshot ketika tombol Tambah Karakter ditekan tanpa mengisi nama.

![Error Nama Kosong] ![alt text](<Screenshot 2026-12-07 155846.png>)

### 2. Error Nama Duplikat

Masukkan screenshot ketika pengguna memasukkan nama karakter yang sudah terdaftar.

![Error Nama Duplikat] ![alt text](<Screenshot 2026-12-07 155809.png>)

### 3. Karakter Berhasil Ditambahkan

Masukkan screenshot ketika karakter baru berhasil ditambahkan dan muncul dalam daftar karakter.

![Karakter Berhasil Ditambahkan] ![alt text](<Screenshot 2026-12-07 155909.png>)

## D. Tabel Pengujian

| No. | Input | Hasil Diharapkan | Hasil Nyata | Lapisan yang Menangkap |
|---|---|---|---|---|
| 1 | Nama kosong | Menampilkan pesan nama wajib diisi | Belum diuji | View |
| 2 | Nama lebih dari 20 karakter | Menampilkan pesan batas panjang nama | Belum diuji | View |
| 3 | Nama menggunakan angka | Menampilkan pesan format nama salah | Belum diuji | View |
| 4 | Nama dengan spasi ganda | Menampilkan pesan format nama salah | Belum diuji | View |
| 5 | Nama duplikat | Menampilkan pesan nama sudah digunakan | Belum diuji | View dan Model |
| 6 | WARRIOR level 99 | Karakter berhasil ditambahkan | Belum diuji | Model |
| 7 | MAGE level 61 | Karakter ditolak | Belum diuji | Model |
| 8 | MAGE level 60 | Karakter berhasil ditambahkan | Belum diuji | Model |
| 9 | Level 0 | Input ditolak | Belum diuji | View |
| 10 | Jumlah karakter sudah 20 | Karakter baru ditolak | Belum diuji | Model |

Catatan: Kolom hasil nyata akan diperbarui berdasarkan pengujian langsung pada aplikasi. Apabila terdapat perbedaan antara hasil yang diharapkan dan hasil nyata, kode akan diperiksa dan diperbaiki pada lapisan yang sesuai sebelum pengumpulan.

## E. Kompromi Sementara

Pada Sprint ini, penggunaan `ActionListener` masih dilakukan secara minimal untuk menangani aksi tombol Tambah Karakter. Selain itu, View masih memanggil `CharacterManager.addCharacter()` secara langsung untuk menambahkan karakter. Pendekatan ini digunakan agar integrasi antara form dan pengelolaan data dapat berjalan dengan sederhana. Pada Pertemuan 9, arsitektur diharapkan dapat dikembangkan dengan pemisahan tanggung jawab yang lebih baik melalui pola desain yang lebih terstruktur.

## F. Analisis Input dan Validasi

Analisis konseptual mengenai input dan validasi pada aplikasi Character Manager dijelaskan dalam dokumen Google Docs berikut:

**Link Google Docs:** https://docs.google.com/document/d/1eWjRLTS9jz4oIvZ3jvpcRmPjbZJ6Y8xEsiHP7lGblxc/edit?usp=sharing

Dokumen berisi pembahasan mengenai:
1. Prinsip pemilihan komponen berdasarkan ruang nilai yang sah.
2. Perbedaan validasi format dan validasi makna.
3. Pentingnya validasi dua lapis pada View dan Model.
4. Prinsip umpan balik kesalahan yang baik.
5. Penggunaan casting, NumberFormatException, ClassCastException, dan kompromi sementara pada Sprint.

## G. Teknologi yang Digunakan

- Bahasa Pemrograman: Java
- GUI: Java Swing
- IDE: Visual Studio Code
- Version Control: Git dan GitHub

## H. Kesimpulan

Melalui pengembangan TP14, aplikasi Character Manager memiliki sistem validasi yang lebih terstruktur. Validasi pada View membantu pengguna memperbaiki kesalahan input sebelum data diproses, sedangkan validasi pada Model memastikan aturan tetap diterapkan meskipun data berasal dari sumber lain.

Pengembangan ini juga membantu memahami pentingnya pemisahan tanggung jawab antara View dan Model dalam penerapan konsep Object-Oriented Programming (OOP).

---

**TP14 – Character Manager**  
Program Studi Sistem Informasi  
Universitas Prima Indonesia