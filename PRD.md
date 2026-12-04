# Product Requirements Document (PRD): Cinema Booking System

**Status:** Spesifikasi hasil klarifikasi — siap menjadi acuan implementasi.

## 1. Core User Flows

Aplikasi CLI digunakan oleh petugas/pengguna tanpa login atau pembagian hak akses. Tujuannya adalah mencatat pemesanan tiket dan menghitung tagihan secara otomatis.

### 1.1 Menu utama

1. Pesan tiket.
2. Lihat riwayat pemesanan.
3. Keluar.

### 1.2 Pemesanan tiket

1. Sistem menampilkan daftar film tetap yang tersedia saat aplikasi dimulai.
2. Pengguna memilih satu film dan satu kategori tiket: Standard, Deluxe, Premium, atau Mahasiswa.
3. Sistem mengambil harga dasar tetap sesuai kategori; pengguna tidak memasukkan harga secara manual.
4. Pengguna memasukkan jumlah tiket (bilangan bulat positif). Sistem memvalidasi pilihan, harga dasar, dan jumlah tiket.
5. Sistem menghitung subtotal, biaya admin melalui polimorfisme, serta total pembayaran.
6. Sistem membuat Order dengan ID unik dan waktu pemesanan, lalu menyimpannya sekali ke riwayat in-memory.
7. Sistem menampilkan struk berisi ID pesanan, waktu, judul film, kelas, harga dasar, jumlah tiket, subtotal, persentase dan nominal biaya admin, serta total pembayaran.
8. Sistem kembali ke menu utama.

### 1.3 Riwayat dan keluar

- Menu riwayat menampilkan seluruh pesanan yang berhasil dalam sesi berjalan, sesuai urutan pemesanan. Jika kosong, tampilkan pesan bahwa belum ada pesanan.
- Menu keluar mengakhiri aplikasi secara normal. Riwayat hilang setelah aplikasi ditutup.

### 1.4 Aturan bisnis

| Kategori | Class | Harga dasar per tiket | Biaya admin | Total per tiket |
|---|---|---:|---:|---:|
| Standard | StandardCinema | Rp35.000 | 10% | Rp38.500 |
| Deluxe | DeluxeCinema | Rp50.000 | 12% | Rp56.000 |
| Premium | PremiumCinema | Rp75.000 | 20% | Rp90.000 |
| Mahasiswa | MahasiswaCinema | Rp25.000 | 5% | Rp26.250 |

- Subtotal = harga dasar × jumlah tiket.
- Biaya admin = subtotal × persentase admin kategori.
- Total pembayaran = subtotal + biaya admin.
- Biaya admin berlaku untuk setiap tiket, bukan sekali per transaksi.
- Harga dasar harus positif dan finite (bukan NaN atau Infinity), termasuk pada saat pembuatan objek model.
- Jumlah tiket harus berupa bilangan bulat positif dalam rentang tipe int. Tidak ada batas kuota kursi bisnis yang ditetapkan.
- Kelas Mahasiswa dapat dipilih tanpa verifikasi identitas; tidak ada aturan verifikasi yang disepakati.
- Ringkasan pembayaran merupakan tagihan, bukan bukti bahwa uang telah diterima. Tidak ada pembayaran tunai, kembalian, atau payment gateway.

## 2. Data Model & Schema

### 2.1 Entity dan atribut

| Entity/Class | Atribut | Tipe | Ketentuan |
|---|---|---|---|
| Cinema (abstract) | id | String | ID kategori unik, tidak kosong |
| Cinema (abstract) | name | String | Nama kategori, tidak kosong |
| Cinema (abstract) | price | Double | Harga dasar positif, finite |
| Movie | id | String | ID film unik, tidak kosong |
| Movie | title | String | Judul film, tidak kosong |
| Order | orderId | String | ID pesanan unik dalam sesi |
| Order | cinema | Cinema | Referensi kategori terpilih, tidak null |
| Order | movie | Movie | Referensi film terpilih, tidak null |
| Order | quantity | int | Lebih besar dari nol |
| Order | totalPay | Double | Hasil perhitungan yang valid, bukan input pengguna |
| Order | createdAt | Date | Waktu pembuatan pesanan, tidak null |

Subtotal dan biaya admin dapat diperoleh dari aturan model; tidak wajib menjadi atribut penyimpanan terpisah. Movie ditambahkan agar film terpilih tercatat dalam pesanan. Data katalog dan pesanan yang telah dibuat sebaiknya tidak dapat diubah sembarangan; lindungi nilai Date yang mutable.

### 2.2 Pewarisan dan relasi

- StandardCinema, DeluxeCinema, PremiumCinema, dan MahasiswaCinema mewarisi Cinema.
- Cinema menyediakan kontrak abstrak perhitungan biaya admin; tiap subclass mengimplementasikan tarifnya sendiri.
- Satu Movie dapat dirujuk oleh banyak Order; setiap Order merujuk tepat satu Movie.
- Satu Cinema dapat dirujuk oleh banyak Order; setiap Order merujuk tepat satu Cinema.

### 2.3 Penyimpanan

- Katalog film dan kategori diinisialisasi saat aplikasi dimulai.
- Riwayat menggunakan ArrayList<Order> dalam memori, bukan database atau file lokal.
- Riwayat hanya menerima Order valid dan tidak mengekspos koleksi internal untuk perubahan langsung dari View.

## 3. Tech Stack & Constraints

- Bahasa: Java, JDK 17 atau lebih baru.
- Antarmuka: Console/CLI.
- Arsitektur: MVC (Model-View-Controller).
- Penyimpanan: In-Memory ArrayList; satu sesi proses lokal.
- Paradigma: OOP (abstraction, encapsulation, inheritance, polymorphism).

| Lapisan | Tanggung jawab |
|---|---|
| Model | Entity Movie, Cinema, empat subclass, Order; validasi domain dan perhitungan subtotal, admin, serta total; pengelolaan data riwayat. |
| View | Menu, pembacaan input terminal, daftar film dan kelas, pesan error, struk, tampilan riwayat. |
| Controller | Mengatur alur menu, memvalidasi pilihan, mengoordinasikan Model dan View, menangani exception serta pengulangan input. |
| Entry point | Inisialisasi katalog, penyimpanan, View dan Controller; menjalankan aplikasi. |

### 3.1 Larangan keras dan Clean Code

- Dilarang menggunakan instanceof untuk menghitung biaya admin. Dilarang pula mengganti polimorfisme dengan if/switch berdasarkan jenis Cinema dalam logika biaya admin.
- Patuhi Open/Closed Principle: kelas baru dapat ditambahkan tanpa mengubah class perhitungan yang telah ada. Registrasi kelas baru pada katalog diperbolehkan; percabangan menu untuk navigasi bukan percabangan biaya admin.
- Patuhi Single Responsibility Principle: Model Order tidak boleh membaca input atau mencetak output. Seluruh output terminal berada di View.
- Gunakan camelCase untuk variabel dan method, PascalCase untuk class, nama yang bermakna, serta hindari duplikasi logika.
- Pertahankan tipe Double dan Date sesuai skema acuan. Format uang menggunakan rupiah tanpa pecahan untuk tarif dan harga yang disepakati. Tidak menggunakan pembulatan antara langkah perhitungan yang mengubah hasil yang diharapkan.
- Validasi domain tetap dilakukan meskipun input CLI telah diperiksa; gunakan exception yang sesuai, misalnya IllegalArgumentException untuk nilai domain tidak valid.

### 3.2 Penanganan error (edge cases)

| Kondisi | Respons yang diharapkan |
|---|---|
| Menu, film, atau kelas di luar pilihan | Pesan error dan ulangi pilihan terkait |
| Input kosong, huruf atau desimal untuk pilihan/jumlah | Pesan error dan ulangi input terkait |
| Jumlah tiket nol, negatif, atau melebihi rentang int | Tolak, tangani exception parsing/validasi, ulangi jumlah |
| Harga model nol, negatif, null, NaN, Infinity | Tolak melalui exception; jika berasal dari katalog internal, jangan membuat pesanan dari kategori rusak |
| Referensi film/kategori tidak valid | Tolak; jangan simpan Order |
| Riwayat kosong | Tampilkan pesan informatif, kembali ke menu |
| Input terminal berakhir (EOF) | Keluar dengan aman tanpa menyimpan pesanan yang belum lengkap |

Input valid sebelumnya dipertahankan ketika satu input salah. Pesanan tidak valid tidak boleh masuk riwayat, dan percobaan input ulang tidak boleh membuat duplikasi pesanan. Error konfigurasi internal harus dilaporkan secara jelas; meminta pengguna mengulang input saja tidak menyelesaikan harga katalog yang rusak.

### 3.3 Di luar ruang lingkup

Login, CRUD film, jadwal tayang, pemilihan nomor kursi, inventaris kursi, pembatalan, pembayaran aktual, diskon tambahan, GUI/web/mobile, database, penyimpanan permanen dan akses multiuser tidak termasuk versi ini.

## 4. Acceptance Criteria

| ID | Kriteria penerimaan |
|---|---|
| AC-01 | Saat dijalankan, aplikasi menampilkan menu tiga pilihan dan katalog film tetap dapat dipilih melalui menu pesan tiket. |
| AC-02 | Keempat kategori dan harga dasar sesuai tabel aturan bisnis. Pengguna tidak diminta memasukkan harga. |
| AC-03 | Biaya admin dan total pembayaran benar untuk satu atau beberapa tiket sesuai tabel pengujian. |
| AC-04 | Harga tidak valid atau jumlah tiket <= 0 ditolak oleh validasi domain melalui exception. Input bukan bilangan bulat, kosong, atau di luar rentang juga ditangani. |
| AC-05 | Input menu, film, kelas, atau jumlah yang salah menampilkan error dan mengulang hanya tahap yang salah tanpa crash atau menyimpan pesanan tidak valid. |
| AC-06 | Pemesanan berhasil menghasilkan satu Order dengan ID unik, film, kategori, jumlah, total dan waktu; struk memuat informasi biaya secara lengkap. |
| AC-07 | Setelah struk, menu utama ditampilkan kembali. Riwayat menampilkan seluruh pesanan sesi berjalan, termasuk beberapa pesanan, dan menangani keadaan kosong. |
| AC-08 | Menu keluar menghentikan program secara normal; sesi baru tidak memuat riwayat sebelumnya. |
| AC-09 | Penambahan subclass Cinema baru tidak memerlukan perubahan class perhitungan lama; tidak ada instanceof atau percabangan jenis untuk perhitungan admin. |
| AC-10 | Model Order tidak berisi logika input/output; pembagian MVC jelas. |
| AC-11 | Nama variabel dan method menggunakan camelCase; nama class menggunakan PascalCase. |
| AC-12 | Aplikasi dapat dikompilasi dan berjalan dengan JDK 17+ tanpa database. |

### 4.1 Test case perhitungan

| Kategori | Jumlah | Subtotal (Rp) | Admin (Rp) | Total (Rp) |
|---|---:|---:|---:|---:|
| Standard | 1 | 35.000 | 3.500 | 38.500 |
| Deluxe | 1 | 50.000 | 6.000 | 56.000 |
| Premium | 1 | 75.000 | 15.000 | 90.000 |
| Mahasiswa | 1 | 25.000 | 1.250 | 26.250 |
| Standard | 3 | 105.000 | 10.500 | 115.500 |
| Deluxe | 3 | 150.000 | 18.000 | 168.000 |
| Premium | 3 | 225.000 | 45.000 | 270.000 |
| Mahasiswa | 3 | 75.000 | 3.750 | 78.750 |

## 5. Asumsi dan keputusan desain tambahan

- Judul dan jumlah film belum ditentukan; gunakan katalog contoh tetap, dengan minimal dua film untuk menguji pemilihan. Judul dapat diganti tanpa mengubah logika bisnis.
- Format ID, waktu, mekanisme registrasi kategori, dan struktur paket Java diserahkan pada desain implementasi, dengan syarat ID unik dalam sesi.
- Tidak ada batas maksimum tiket bisnis yang disepakati; rentang int menjadi batas teknis, bukan kapasitas bioskop.
- Penanganan EOF, riwayat kosong, harga non-finite, dan perlindungan data model merupakan tambahan defensif dari rancangan arsitektur, bukan keputusan eksplisit pengguna.
- Dokumen ini merupakan spesifikasi, bukan laporan bahwa aplikasi telah dibuat atau pengujian telah lulus.
