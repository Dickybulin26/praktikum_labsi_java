# Praktikum Labsi Java — PTA 2026/2027

Kumpulan tugas **Praktikum Laboratorium Sistem Informasi** (Universitas Gunadarma, PTA 2026/2027) untuk mata kuliah **Pemrograman Java**, dibimbing Ketua Asisten Stefy Ruslanda.

| Praktikum | Topik | Konsep Utama |
|---|---|---|
| Minggu ke-1 | Sistem Informasi Hewan | OOP: Encapsulation, Inheritance, Polymorphism |
| Minggu ke-2 | Evaluasi Mahasiswa | Percabangan: if, if-else, if-else if-else, nested if, switch-case |
| Minggu ke-3 | Pola Bangun | Perulangan: for, while, do-while (nested loop) |
| Minggu ke-4 | Sistem Validasi Data Mahasiswa | Exception Handling: throw, try, catch, finally |

**Identitas praktikan:** Dicky Asqaeliany Ibnul Hakim — NPM 20125258 — Kelas 2KB04 — Baris 1

---

## Isi Repo

```text
praktikum_labsi_java/
├── README.md        <- penjelasan repo (file ini)
├── .gitignore       <- *.class dan folder build diabaikan
├── p1/              # Praktikum ke-1 — Sistem Informasi Hewan (OOP)
│   ├── soal.jpeg
│   ├── Hewan.java
│   ├── Kucing.java
│   ├── Sapi.java
│   ├── Main.java
│   ├── result.png
│   ├── screenshot_output.png
│   └── LA_M1_LABSI_JAVA_20125258_DICKY_2KB04.pdf   (laporan akhir M-1)
├── p2/              # Praktikum ke-2 — Evaluasi Mahasiswa (Percabangan)
│   ├── Materi_Java_2KB04_p2.pdf
│   ├── EvaluasiMahasiswa.java                     (program utama tugas)
│   ├── Main.java / MainScanner.java               (latihan materi)
│   └── LA_M2_LABSI_JAVA_20125258_DICKY_2KB04.pdf   (laporan akhir M-2)
├── p3/              # Praktikum ke-3 — Pola Bangun (Perulangan)
│   ├── soal_LA_m3.jpeg
│   ├── soal_LP_m4.jpeg
│   ├── PolaBangun.java                            (program utama tugas)
│   ├── Main.java                                  (eksperimen nested loop)
│   └── LA_M3_LABSI_JAVA_20125258_DICKY_2KB04.pdf   (laporan akhir M-3)
└── p4/              # Praktikum ke-4 — Sistem Validasi Data Mahasiswa (Exception Handling)
    ├── Java - Pert4_2KB04.pdf                     (materi pertemuan 4)
    ├── ValidasiMahasiswa.java                     (program utama tugas)
    ├── Main.java                                  (latihan try-catch, throw, finally)
    └── LA_M4_LABSI_JAVA_20125258_DICKY_2KB04.docx  (laporan akhir M-4, format Word)
```

---

## P1 — Sistem Informasi Hewan (OOP)

Program Java sederhana bertema Sistem Informasi Hewan dengan menerapkan **Object-Oriented Programming**.

### Konsep OOP yang dipakai

1. **Encapsulation** — atribut `nama` di `Hewan` dibuat `private`, diakses lewat `getNama()` / `setNama()`.
2. **Inheritance** — `Kucing extends Hewan` dan `Sapi extends Hewan`, jadi tidak perlu menulis ulang atribut `nama`.
3. **Polymorphism (Overriding)** — method `bersuara()` yang sama punya perilaku berbeda:
   - `Kucing` -> `Suara: Meong!`
   - `Sapi` -> `Suara: Mooo!`

### Penjelasan file

- **Hewan.java** — parent class: menyimpan `nama` (private) + `getter`/`setter` + `bersuara()` default.
- **Kucing.java / Sapi.java** — subclass: mewarisi `Hewan`, meng-override `bersuara()` dengan suara khas masing-masing.
- **Main.java** — program utama: membuat objek `Kucing` (Milo) dan `Sapi` (Sapi Momo), menampilkan nama + jenis + suara.

### Cara compile & run

```bash
cd p1
javac *.java
java Main
```

### Contoh output

```text
=== Informasi Hewan ===

Nama Hewan: Milo
Jenis Hewan: Kucing
Suara: Meong!

Nama Hewan: Sapi Momo
Jenis Hewan: Sapi
Suara: Mooo!
```

### Alur logika singkat

1. Cetak judul.
2. Buat objek `Kucing`, set nama `Milo`, tampilkan nama + jenis, panggil `bersuara()`.
3. Buat objek `Sapi`, set nama `Sapi Momo`, tampilkan nama + jenis, panggil `bersuara()`.
4. Java otomatis memilih versi `bersuara()` sesuai tipe objek asli (polymorphism).

### Syarat lulus (wajib cek)

- `private String nama` di `Hewan.java`
- Ada `getNama` dan `setNama`
- `Kucing extends Hewan`, `Sapi extends Hewan`
- Ada `@Override` pada `bersuara()` di kedua subclass
- `Main` memakai `setNama`, `getNama`, dan `bersuara()`
- Output sama persis dengan contoh di atas

---

## P2 — Evaluasi Mahasiswa (Percabangan)

Program untuk mengevaluasi hasil ujian mahasiswa. Input dibaca dari keyboard memakai `Scanner`, lalu seluruh struktur kondisi pada materi Pertemuan 2 diterapkan: `if`, `if-else`, `if-else if-else`, `nested if`, dan `switch-case`.

### Konsep percabangan yang dipakai

1. **`if`** — validasi nilai ujian pada rentang 0-100; jika tidak valid, program berhenti dengan pesan "Nilai tidak valid".
2. **`if-else`** — kelulusan dengan nilai minimal 60 (`Lulus` / `Tidak Lulus`).
3. **`if-else if-else`** — predikat nilai: 80-100 `A`, 70-79 `B`, 60-69 `C`, di bawah 60 `D`.
4. **`nested if`** — pemeriksaan kehadiran (minimal 75%) hanya dilakukan jika mahasiswa dinyatakan lulus.
5. **`switch-case`** — menu informasi: pilihan 1 (nama & nilai), 2 (status kelulusan), 3 (predikat), selain itu `Menu tidak tersedia`.

### Penjelasan file

- **EvaluasiMahasiswa.java** — program utama tugas: membaca input (nama, nilai, kehadiran), memvalidasi, menentukan status kelulusan, predikat, kehadiran, lalu menampilkan menu informasi.
- **Main.java / MainScanner.java** — latihan percabangan dari slide materi (predikat nilai dengan if-else if-else, dan switch-case menu kantin).

### Cara compile & run

```bash
cd p2
javac EvaluasiMahasiswa.java
java EvaluasiMahasiswa
```

Program bersifat interaktif, jadi jalankan langsung di terminal (jangan di-pipe) lalu isi sesuai permintaan.

### Contoh output (input: Dicky / 85 / 80 / menu 2)

```text
Nama Mahasiswa      : Dicky
Nilai Ujian (0-100) : 85
Kehadiran (%)       : 80
Nilai valid
Status: Lulus
Kehadiran memenuhi syarat
Predikat: A

=== Menu Informasi ===
1. Nama dan nilai mahasiswa
2. Status kelulusan
3. Predikat nilai
Pilih menu: 2

Informasi: Status kelulusan
Dicky dinyatakan Lulus
```

### Alur logika singkat

1. Baca nama, nilai, dan persentase kehadiran dari keyboard (`Scanner`).
2. Tentukan `hadirMemenuhi` = kehadiran minimal 75%.
3. `if` cek nilai 0-100; jika invalid, cetak pesan dan selesai.
4. `if-else` tentukan status kelulusan, lalu cetak `Status: ...`.
5. `nested if`: jika lulus, cek kehadiran dan cetak hasilnya.
6. `if-else if-else` tentukan predikat, lalu cetak `Predikat: ...`.
7. `switch-case` membaca pilihan menu dan menampilkan informasi sesuai pilihan.
8. Tutup `Scanner` dengan `input.close()`.

### Syarat lulus (wajib cek)

- Ada `import java.util.Scanner` dan `input.close()` di akhir program
- Variabel nama, nilai, dan kehadiran (ketentuan 1)
- `if` untuk validasi rentang 0-100 (ketentuan 2)
- `if-else` untuk kelulusan minimal 60 (ketentuan 3)
- `if-else if-else` untuk predikat A/B/C/D (ketentuan 4)
- `nested if` untuk pemeriksaan kehadiran saat lulus (ketentuan 5)
- `switch-case` untuk menu 1/2/3 + `default` (ketentuan 6)

---

## P3 — Pola Bangun (Perulangan)

Program untuk menampilkan pola bangun menggunakan **jenis-jenis perulangan berbeda**: segitiga siku-siku (`for`), segitiga sama sisi (`do-while`), persegi (`while`), plus **piramida terbalik** (tambahan soal, input tinggi via `Scanner`).

### Konsep perulangan yang dipakai

1. **`for` loop** — segitiga siku-siku: angka dicetak sesuai nomor baris (`1`, `2 2`, `3 3 3`, dst). Loop luar mengatur baris, loop dalam mengatur banyaknya angka per baris (`j <= i`).
2. **`do-while` loop** — segitiga sama sisi: piramida `*` rata tengah. Kolom spasi (`kolom <= spasi`) dicetak lebih dulu, baru bintang; jumlah bintang ganjil (`2*baris - 1` = 1, 3, 5, 7, 9). Karena `do-while`, blok dijamin jalan minimal satu kali.
3. **`while` loop** — persegi: setiap baris dicetak dengan angka yang sama (`1 1 1 1 1` s.d. `5 5 5 5 5`). Loop luar = baris, loop dalam = kolom.
4. **`Scanner` + nested `for` (tambahan)** — piramida terbalik: ukuran tinggi dibaca dari keyboard, tiap baris jumlah bintang berkurang dan spasi kiri bertambah, bintang dipisah spasi.

### Penjelasan file

- **PolaBangun.java** — program utama tugas: empat pola dalam satu program (tiga pola soal + piramida terbalik tambahan dengan `Scanner`).
- **Main.java** — eksperimen nested loop pribadi (for, for-each, while, do-while, break/continue).

### Cara compile & run

```bash
cd p3
javac PolaBangun.java
java PolaBangun
```

Program meminta tinggi piramida terbalik di awal (ketik angka, misal `5`).

### Contoh output (tinggi = 5, sama dengan contoh di soal)

```text
Masukkan tinggi piramida terbalik: 5
Segitiga Siku-Siku:
1
2 2
3 3 3
4 4 4 4
5 5 5 5 5

Segitiga Sama Sisi:
    *
   ***
  *****
 *******
*********

Persegi:
1 1 1 1 1
2 2 2 2 2
3 3 3 3 3
4 4 4 4 4
5 5 5 5 5

Piramida Terbalik:
* * * * *
 * * * *
  * * *
   * *
    *
```

### Alur logika singkat

1. Program membaca `tinggi` piramida terbalik dari keyboard (`Scanner`).
2. **Segitiga siku-siku (for):** baris `i` dari 1-5; di dalamnya loop `j` dari 1 sampai `i` mencetak angka `i` dipisah spasi, lalu pindah baris.
3. **Segitiga sama sisi (do-while):** per baris, hitung `spasi = 5 - baris` dan `lebar = spasi + (2*baris - 1)`; loop kolom mencetak spasi dulu, lalu bintang sampai `lebar`, baru pindah baris.
4. **Persegi (while):** baris `b` dari 1-5; loop dalam mencetak angka `b` lima kali dipisah spasi, lalu pindah baris.
5. **Piramida terbalik (tambahan, for):** baris `i` dari `tinggi` turun ke 1; cetak `tinggi - i` spasi, lalu `i` bintang dipisah spasi, lalu pindah baris.
6. Tutup `Scanner` dengan `input.close()`.

### Syarat lulus (wajib cek)

- Segitiga siku-siku memakai `for` dan angka mengikuti nomor baris
- Segitiga sama sisi memakai `do-while` dan pola karakter `*`
- Persegi memakai `while` dan angka sama pada setiap baris
- Output tiga pola sama dengan contoh output di soal
- Piramida terbalik (tambahan): `Scanner` untuk tinggi + nested loop, bentuk piramida terbalik seperti contoh gambar soal

---

## P4 — Sistem Validasi Data Mahasiswa (Exception Handling)

Program untuk memvalidasi data mahasiswa (nama dan umur) menggunakan **exception handling**: `throw` untuk melempar kesalahan, `try-catch` untuk menanganinya, dan `finally` untuk proses yang selalu dijalankan.

### Konsep exception handling yang dipakai

1. **`throw`** — method `validasiMahasiswa()` melempar `IllegalArgumentException` jika nama kosong atau umur kurang dari 17 tahun.
2. **`try`** — membungkus proses validasi nama dan umur.
3. **`catch`** — menangkap `IllegalArgumentException` lalu menampilkan pesan `Validasi gagal: ...` sesuai penyebabnya.
4. **`finally`** — selalu dijalankan, baik data valid maupun tidak valid, untuk menampilkan `Proses validasi selesai.`.
5. **Variabel dan parameter** — `nama` bertipe `String` dan `umur` bertipe `int` menjadi parameter method `validasiMahasiswa(String nama, int umur)`.

### Penjelasan file

- **ValidasiMahasiswa.java** — program utama tugas: method `validasiMahasiswa()` berisi validasi + `try-catch-finally`, lalu `main()` menguji tiga variasi data.
- **Main.java** — latihan exception handling dari materi (try-catch, multiple catch, finally, throw, throws).

### Cara compile & run

```bash
cd p4
javac ValidasiMahasiswa.java
java ValidasiMahasiswa
```

### Contoh output

```text
Data mahasiswa valid.
Nama: Sekala
Umur: 20 tahun
Proses validasi selesai.

Validasi gagal: Nama mahasiswa tidak boleh kosong!
Proses validasi selesai.

Validasi gagal: Umur mahasiswa minimal 17 tahun!
Proses validasi selesai.
```

### Alur logika singkat

1. `main()` memanggil `validasiMahasiswa()` tiga kali: data valid (`Sekala`, 20), nama kosong (`""`, 20), dan umur di bawah 17 (`Sekala`, 16).
2. Di dalam `try`, nama diperiksa lebih dulu dengan `nama == null || nama.trim().isEmpty()`. Jika kosong, `throw new IllegalArgumentException("Nama mahasiswa tidak boleh kosong!")`.
3. Jika nama lolos, umur diperiksa dengan `umur < 17`. Jika kurang, `throw new IllegalArgumentException("Umur mahasiswa minimal 17 tahun!")`.
4. Jika kedua validasi lolos, program menampilkan `Data mahasiswa valid.`, lalu nama dan umur.
5. Exception yang dilempar ditangkap `catch (IllegalArgumentException e)` dan ditampilkan sebagai `Validasi gagal: <pesan>`.
6. Blok `finally` selalu menampilkan `Proses validasi selesai.` di setiap variasi.
7. `System.out.println()` di antara pemanggilan memberi baris kosong agar hasil tiap variasi mudah dibaca.

### Syarat lulus (wajib cek)

- Variabel `nama` bertipe `String` dan `umur` bertipe `int`
- Ada method `validasiMahasiswa()`
- `throw` menghasilkan exception saat nama kosong atau umur kurang dari 17
- Ada `try-catch` untuk menangani exception
- Ada `finally` yang menampilkan `Proses validasi selesai.`
- Data valid menampilkan nama dan umur
- Minimal tiga variasi data (valid dan tidak valid) diuji

---

## Laporan Akhir

Laporan sudah final (M-1 s.d. M-3 dalam bentuk PDF, M-4 dalam bentuk Word):

- `p1/LA_M1_LABSI_JAVA_20125258_DICKY_2KB04.pdf`
- `p2/LA_M2_LABSI_JAVA_20125258_DICKY_2KB04.pdf`
- `p3/LA_M3_LABSI_JAVA_20125258_DICKY_2KB04.pdf`
- `p4/LA_M4_LABSI_JAVA_20125258_DICKY_2KB04.docx` (format Word)

Isi laporan: tujuan praktikum, source code, hasil eksekusi (output), penjelasan alur logika, dan kesimpulan.

---

## Catatan Teknis

- Semua program berada dalam satu folder per pertemuan, **tanpa `package`**, agar mudah di-compile (`javac *.java`).
- File `*.class` adalah bytecode hasil compile dan **sudah diabaikan** lewat `.gitignore` — cukup di-regenerate dengan `javac`.
- Nama file Java wajib sama persis dengan nama class (case-sensitive).
