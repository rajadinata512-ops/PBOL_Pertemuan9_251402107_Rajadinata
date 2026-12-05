# PBOL Pertemuan 9 – Galeri Hewan

- **Nama:** Muhammad Rajadinata Nasution

- **NIM:** 251402107

Aplikasi Galeri Hewan berbasis `JFrame` (Java Swing) yang menampilkan tiga hewan (Anjing, Kucing, Hamster) beserta suaranya. Pengguna berinteraksi lewat menu bar, mouse (hover dan klik pada gambar), dan tombol.

## Struktur Project

```
PBOL_pertemuan9_251402107_Rajadinata/
├── pom.xml
├── .gitignore
├── dog.jpg, cat.jpg, hamster.jpg   ← gambar hewan
├── icon.png                        ← ikon jendela (telapak kaki kucing)
├── README.md
└── src/main/java/pbol/pertemuan9/Soal1MRN.java
```

## Cara Menjalankan

- **IntelliJ IDEA:** buka folder project (project Maven, Java 21), lalu Run `Soal1MRN`.
- **Terminal:** dari folder project jalankan
  `java src/main/java/pbol/pertemuan9/Soal1MRN.java`

Program dijalankan dengan folder project sebagai *working directory* agar file gambar ditemukan. Jika gambar tidak ada, kartu menampilkan teks pengganti `[nama file tidak ditemukan]` berlatar abu-abu tanpa error.

## Fitur Sesuai Ketentuan

| Bagian | Isi |
|---|---|
| A. Frame | `extends JFrame`, judul "Galeri Hewan", 750×480 piksel, muncul di tengah layar, `BorderLayout(10, 10)`, Look and Feel sistem operasi |
| B. Menu | File → Sapa Semua Hewan, separator, Keluar; Bantuan → Cara Interaksi. Setiap item punya `ActionListener` |
| C. Kartu | `GridLayout(1, 3)` latar putih + padding; urutan Anjing, Kucing, Hamster; gambar di-resize 190×190; label suara tebal; teks pengganti abu-abu; satu method `buatKartuHewan(...)` dipanggil 3 kali |
| D. Mouse | `MouseAdapter`: hover = border biru + teks biru + tanda seru; keluar = kembali semula; klik = dialog `Sapa <nama hewan>` dengan sapaan berbeda; kursor tangan |
| E. Tombol & Keluar | Tombol "Sapa Mereka!" tebal, selebar jendela, kursor tangan, dialog "Sapaan Terkirim" 4 baris; `WindowAdapter` + satu method `konfirmasiKeluar()` untuk tombol X dan menu Keluar (Ya/Tidak) |
| F. Komentar | Setiap baris kode diberi komentar singkat di atasnya yang menjelaskan logikanya |

## Improvisasi

- Ikon jendela bergambar telapak kaki kucing (`icon.png`)
- Shortcut keyboard: **Ctrl+S** Sapa Semua Hewan, **Ctrl+Q** Keluar, **F1** Cara Interaksi
- Mnemonic menu: **Alt+F** (File), **Alt+B** (Bantuan)
- Popup menu klik kanan pada setiap gambar (Sapa hewan ini / Sapa Semua Hewan)
- Tooltip pada gambar dan tombol
- Border hover tidak menggeser gambar (border kosong setebal border biru dipasang sejak awal)
- Tombol dialog konfirmasi berbahasa Indonesia (Ya/Tidak)