# Rasya-Akhmad_2609076059
Tugas UTS Algoritma dan Pemrograman
📖 Latar Belakang

Listrik adalah kebutuhan utama rumah tangga, dan besar tagihannya ditentukan oleh jumlah energi yang dipakai peralatan elektronik. Banyak orang belum mengetahui peralatan mana yang paling banyak menyedot energi dan berapa biaya yang harus dibayar setiap bulan. Dengan mengetahui daya, lama pemakaian, dan tarif listrik, konsumsi energi dapat dihitung dan dikendalikan.

Program ini menghitung konsumsi energi dan biaya listrik bulanan dari lima peralatan: AC, kulkas, televisi, kipas angin, dan setrika. Selain itu, program ini menjadi latihan percabangan (if, else if, else, dan if bersarang) yang dipakai untuk:

memvalidasi input pengguna,
memilih peralatan beserta dayanya,
menentukan kategori konsumsi energi.
Rumus yang Digunakan
text
Energi (kWh) = Daya (W) × Lama pemakaian per hari (jam) × Jumlah hari ÷ 1000
Biaya (Rp)   = Energi (kWh) × Tarif per kWh

Tarif listrik diasumsikan Rp1.500/kWh, dan daya tiap peralatan adalah nilai asumsi.

✨ Fitur
Menu pilihan lima peralatan rumah tangga.
Validasi bertahap untuk pilihan peralatan, lama pemakaian, dan jumlah hari.
Perhitungan energi (kWh) dan biaya per bulan.
Pengelompokan konsumsi: Hemat, Sedang, atau Boros.
Tampilan laporan dengan format angka Indonesia (titik sebagai pemisah ribuan, koma sebagai desimal).
Daya Peralatan dan Kategori Konsumsi
No	Peralatan	Daya (W)
1	AC	400
2	Kulkas	150
3	Televisi	100
4	Kipas Angin	50
5	Setrika	350
Energi per bulan	Kategori
≤ 30 kWh	Hemat
> 30 s.d. 100 kWh	Sedang
> 100 kWh	Boros


a. Algoritma
1. Mulai.
2. Tampilkan menu peralatan (1–5) dan tetapkan TARIF = 1500.
3. Baca pilihan.
4. Jika pilihan < 1 atau pilihan > 5, cetak "Pilihan tidak valid!" lalu selesai.
5. Baca jam (lama pemakaian per hari).
6. Jika jam <= 0 atau jam > 24, cetak "Jam pemakaian tidak valid!" lalu selesai.
7. Baca hari (jumlah hari pemakaian dalam sebulan).
8. Jika hari < 1 atau hari > 31, cetak "Jumlah hari tidak valid!" lalu selesai.
9. Tentukan nama dan daya sesuai pilihan:
10. 1 → AC, 400 W
11. 2 → Kulkas, 150 W
12. 3 → Televisi, 100 W
13. 4 → Kipas Angin, 50 W
14. 5 → Setrika, 350 W
15. Hitung energi = daya × jam × hari / 1000.
16. Hitung biaya = energi × TARIF.
17. Tentukan kategori:
18. Jika energi <= 30, maka "Hemat".
19. Jika tidak, dan energi <= 100, maka "Sedang".
20. Jika tidak, maka "Boros".
21. Cetak laporan: peralatan, daya, pemakaian, energi, tarif, biaya, dan kategori.
22. Selesai.

🔀 Flowchart

<img width="1652" height="2427" alt="image" src="https://github.com/user-attachments/assets/ebdd4f14-04c7-45f3-91ef-736691666c32" />


Pada kode, validasi dilakukan bertahap (pilihan, lalu jam, lalu hari). Di flowchart, ketiganya digabung dalam satu kotak keputusan agar lebih ringkas.

🔤 Variabel yang Digunakan
Variabel	Tipe Data	Keterangan
input	Scanner	Objek untuk membaca input dari keyboard
id	Locale	Format lokal Indonesia untuk output (ribuan titik, desimal koma)
TARIF	int (konstanta/final)	Tarif listrik per kWh, yaitu Rp1.500
pilihan	int	Nomor peralatan yang dipilih (1–5)
jam	double	Lama pemakaian per hari (jam), boleh desimal, misalnya 2.5
hari	int	Jumlah hari pemakaian dalam sebulan (1–31)
nama	String	Nama peralatan yang dipilih
daya	int	Daya peralatan dalam watt
energi	double	Konsumsi energi per bulan (kWh)
biaya	double	Biaya listrik per bulan (Rp)
kategori	String	Hasil pengelompokan: Hemat, Sedang, atau Boros
🧪 Studi Kasus
Kasus 1: AC, 8 jam/hari, 30 hari
Input	Nilai
pilihan	1 (AC)
jam	8
hari	30
Energi = 400 × 8 × 30 / 1000 = 96,00 kWh
Biaya = 96 × 1500 = Rp144.000
Kategori: Sedang, karena 30 < 96 ≤ 100.
text
==========================================
        LAPORAN KONSUMSI ENERGI
==========================================
Peralatan        : AC
Daya             : 400 W
Pemakaian        : 8 jam/hari x 30 hari
Energi per bulan : 96,00 kWh
Tarif            : Rp1.500/kWh
------------------------------------------
Biaya per bulan  : Rp144.000
Kategori         : Sedang
==========================================
Kasus 2: Kulkas, 24 jam/hari, 30 hari
Input	Nilai
pilihan	2 (Kulkas)
jam	24
hari	30
Energi = 150 × 24 × 30 / 1000 = 108,00 kWh
Biaya = 108 × 1500 = Rp162.000
Kategori: Boros, karena 108 > 100. Kulkas menyala sepanjang hari, sehingga energinya besar meski dayanya kecil.
Kasus 3: Setrika, 1,5 jam/hari, 20 hari
Input	Nilai
pilihan	5 (Setrika)
jam	1.5
hari	20
Energi = 350 × 1,5 × 20 / 1000 = 10,50 kWh
Biaya = 10,5 × 1500 = Rp15.750
Kategori: Hemat, karena 10,5 ≤ 30.
Kasus 4: Input tidak valid
Input	Hasil
pilihan = 7	Pilihan tidak valid! (program berhenti)
pilihan = 4, jam = 25	Jam pemakaian tidak valid! Harus 0 < jam <= 24.
pilihan = 3, jam = 5, hari = 32	Jumlah hari tidak valid! Harus 1 - 31 hari.
▶️ Cara Menjalankan
