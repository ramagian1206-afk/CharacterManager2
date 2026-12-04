## TP12 — Character Manager Sprint #5
### Layout, UI Responsif & Analisis MVC

Pada Sprint #5, aplikasi Character Manager dikembangkan menjadi versi 0.5. Pengembangan berfokus pada penggunaan Layout Manager, tampilan yang dapat menyesuaikan ukuran jendela, serta pemisahan tanggung jawab antara Model dan View.

### 1. Wireframe Tampilan

```text
+-----------------------------------------------------------+
|                    CHARACTER MANAGER                      |
|-----------------------------------------------------------|
| Total Karakter | Rata-rata Level | Terkuat | Level Up Thor |
|-----------------------------------------------------------|
|                                      |                    |
|  DAFTAR KARAKTER                     |    LEGENDA ROLE    |
|                                      |                    |
|  Arthur  - WARRIOR - Level 5         |    WARRIOR         |
|  Merlin  - MAGE    - Level 8         |    MAGE            |
|  Robin   - ARCHER  - Level 3         |    ARCHER          |
|  Luna    - HEALER  - Level 4         |    HEALER          |
|  Thor    - WARRIOR - Level 7         |                    |
|  Elena   - MAGE    - Level 6         |                    |
|  Nova    - ARCHER  - Level 2         |                    |
|  Ares    - HEALER  - Level 9         |                    |
|                                      |                    |
|-----------------------------------------------------------|
| Aplikasi siap | Total: 8 karakter                    v0.5 |
+-----------------------------------------------------------+
```

### 2. Screenshot Aplikasi
**A. Tampilan ukuran awal**
![alt text](<Screenshot 2026-12-04 160608.png>)


**B. Tampilan ketika jendela dilebarkan**
![alt text](<Screenshot 2026-12-04 161016.png>)

**C. Tampilan ketika jendela dikecilkan hingga scrollbar terlihat**
![alt text](<Screenshot 2026-12-04 161346-1.png>)

### 3. Pengamatan Resize Jendela

| Kondisi | Prediksi | Hasil Pengamatan |
|---|---|---|
| Ukuran awal | Daftar karakter, legenda, statistik, dan status tampil dalam satu jendela | Isi aplikasi tampil sesuai susunan layout |
| Jendela dilebarkan | Area CENTER mendapatkan ruang lebih luas, sedangkan legenda tetap berada di EAST | Area daftar karakter menjadi lebih lebar |
| Jendela dikecilkan | Area daftar karakter menjadi lebih sempit dan scrollbar digunakan untuk melihat daftar | Scrollbar dapat digunakan untuk melihat seluruh karakter |

### 4. Struktur Panel dan Layout

Aplikasi menggunakan `BorderLayout` sebagai layout utama yang membagi tampilan menjadi empat wilayah, yaitu NORTH, CENTER, EAST, dan SOUTH. Panel NORTH berisi judul aplikasi dan panel statistik tambahan yang menggunakan `GridLayout` 2x2. Panel CENTER berisi daftar kartu karakter yang disimpan di dalam `JScrollPane`, sedangkan panel EAST berisi legenda role yang disusun menggunakan `BoxLayout` dengan arah vertikal. Panel SOUTH digunakan sebagai status bar yang menampilkan informasi aplikasi di sebelah kiri dan versi v0.5 di sebelah kanan.

Panel statistik menggunakan `GridLayout` 2x2 karena setiap komponen mendapatkan ruang yang teratur dan ukuran yang seragam. Saya tidak memilih `FlowLayout` karena susunan komponen dapat berpindah baris ketika ruang menyempit, sehingga tampilan statistik menjadi kurang konsisten.

Untuk legenda, saya memilih `BoxLayout` dengan arah Y_AXIS karena setiap role perlu ditampilkan secara vertikal. `GridLayout` tidak dipilih untuk legenda karena semua komponen akan dipaksa memiliki ukuran sel yang sama, padahal legenda lebih cocok disusun mengikuti tinggi masing-masing komponennya.

### 5. Fitur yang Ditambahkan

- Menggunakan empat wilayah `BorderLayout`.
- Menambahkan legenda role secara otomatis berdasarkan `CharacterType.values()`.
- Menampilkan minimal delapan karakter dengan empat jenis role.
- Menambahkan panel statistik menggunakan `GridLayout`.
- Menambahkan status bar dengan informasi di kiri dan versi aplikasi di kanan.
- Menggunakan `JScrollPane` agar daftar karakter dapat digulir.
- Mempertahankan package `model` tanpa perubahan.

### 6. Analisis Google Docs

Dokumen analisis Layout dan MVC TP12:

**Link Google Docs:** [https://docs.google.com/document/d/11PWRSlWAvvMJR6cFtaOOtZaZZXmzQyNfZoici7kjeG4/edit?usp=sharing]

### 7. Informasi Versi

- Nama aplikasi: Character Manager
- Versi: 0.5
- Sprint: Sprint #5
- Tugas: TP12 AP16
