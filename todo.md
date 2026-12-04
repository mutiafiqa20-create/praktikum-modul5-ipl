# Rencana Eksekusi Bertahap (todo.md)

Acuan: PRD.md — Cinema Booking System.

Strategi: vertical slicing. Setelah fondasi minimal tersedia, setiap fitur dikembangkan bersama Model, View, Controller, dan pengujian yang relevan. Semua tugas masih terbuka.

## Slice 1 — Fondasi dan pemesanan Standard

- [ ] Task 1: Siapkan proyek Java JDK 17+ dengan paket model, view, controller dan pengujian.
- [ ] Task 2: Buat abstract class Cinema (id, name, price) dan kontrak perhitungan admin. Validasi harga positif, tidak null, dan finite melalui exception.
- [ ] Task 3: Buat StandardCinema dengan harga Rp35.000 dan admin 10%. Terapkan polymorphism, OCP dan LSP.
- [ ] Task 4: Buat Model Movie dan katalog tetap minimal dua film. Validasi ID dan judul film.
- [ ] Task 5: Buat Model Order dengan orderId, cinema, movie, quantity, totalPay dan createdAt. Validasi referensi, ID, waktu dan jumlah tiket positif melalui exception; lindungi state dan Date. Hitung subtotal, admin dan total tanpa logika input/output (SRP).
- [ ] Task 6: Buat OrderViewer (View) dan OrderController (Controller) untuk memilih film, kelas Standard dan jumlah tiket, serta menampilkan struk lengkap dalam rupiah. Buat Main sebagai entry point MVC.
- [ ] Task 7: Simpan satu Order valid per pemesanan ke ArrayList<Order> dengan ID unik dan waktu pemesanan. Uji alur Standard dari pemilihan film hingga struk: 1 tiket Rp38.500 dan 3 tiket Rp115.500.

**Kriteria selesai:** Pemesanan Standard berhasil dari CLI hingga struk dan pencatatan pesanan (AC-02, AC-03, AC-06, sebagian AC-01).

## Slice 2 — Perluasan kelas bioskop

- [ ] Task 8: Buat DeluxeCinema (Rp50.000, admin 12%), daftarkan dalam katalog pilihan dan uji pemesanan hingga struk: 1 tiket Rp56.000; 3 tiket Rp168.000.
- [ ] Task 9: Buat PremiumCinema (Rp75.000, admin 20%), daftarkan dalam katalog pilihan dan uji pemesanan hingga struk: 1 tiket Rp90.000; 3 tiket Rp270.000.
- [ ] Task 10: Buat MahasiswaCinema (Rp25.000, admin 5%), daftarkan dalam katalog pilihan tanpa verifikasi identitas dan uji pemesanan hingga struk: 1 tiket Rp26.250; 3 tiket Rp78.750.
- [ ] Task 11: Verifikasi subtotal dan admin seluruh kategori sesuai tabel PRD. Pastikan harga tidak dimasukkan pengguna dan tidak ada instanceof atau if/switch berdasarkan tipe Cinema untuk perhitungan admin. Uji substitusi setiap subclass melalui kontrak Cinema (LSP).

**Kriteria selesai:** Empat kelas tersedia dan dapat dipesan melalui alur yang sama tanpa mengubah logika perhitungan lama (AC-02, AC-03, AC-09).

## Slice 3 — Menu utama dan riwayat

- [ ] Task 12: Buat menu utama dengan pilihan Pesan tiket, Lihat riwayat pemesanan, dan Keluar; kembali ke menu setelah struk ditampilkan.
- [ ] Task 13: Tampilkan riwayat ArrayList melalui View sesuai urutan pemesanan, tanpa mengekspos koleksi internal untuk perubahan langsung. Tangani riwayat kosong.
- [ ] Task 14: Implementasikan keluar normal dan uji beberapa pemesanan berturut-turut, ID unik, struk sesuai data tersimpan, serta riwayat kosong pada sesi baru.

**Kriteria selesai:** Pengguna dapat memesan berulang kali, melihat riwayat sesi, dan keluar dengan aman (AC-01, AC-06, AC-07, AC-08).

## Slice 4 — Defensive Programming dan pemulihan error

- [ ] Task 15: Validasi pilihan menu, film dan kelas. Tampilkan pesan error dan ulangi hanya pilihan yang salah.
- [ ] Task 16: Tangani jumlah tiket nol, negatif, kosong, huruf, desimal, dan angka di luar rentang int. Pertahankan pilihan film dan kelas yang sudah valid.
- [ ] Task 17: Uji exception Model untuk harga nol, negatif, null, NaN, Infinity, referensi tidak valid dan jumlah tiket tidak positif. Laporkan konfigurasi katalog rusak tanpa menyimpan pesanan.
- [ ] Task 18: Tangani EOF dengan keluar aman tanpa menyimpan pesanan parsial. Uji input salah diikuti input benar dan pastikan retry tidak membuat pesanan ganda.

**Kriteria selesai:** Input tidak valid ditolak, aplikasi tidak crash akibat kesalahan input, dan hanya pesanan valid disimpan (AC-04, AC-05).

## Slice 5 — Pengujian akhir dan finalisasi

- [ ] Task 19: Buat atau lengkapi Main/Demo dan skenario pengujian normal serta tidak valid untuk seluruh acceptance criteria PRD; catat hasil aktual.
- [ ] Task 20: Uji OCP dengan menambahkan subclass Cinema contoh tanpa mengubah class perhitungan lama; registrasi katalog diperbolehkan. Periksa kepatuhan LSP, MVC dan SRP, terutama larangan input/output pada Model Order.
- [ ] Task 21: Review Clean Code: camelCase untuk variabel dan method, PascalCase untuk class, nama bermakna, tanpa duplikasi rumus. Pertahankan tipe Double dan Date sesuai PRD.
- [ ] Task 22: Kompilasi dan jalankan aplikasi dengan JDK 17+ tanpa database. Perbaiki temuan pengujian dan uji ulang.
- [ ] Task 23: Buat README berisi cara menjalankan aplikasi dan pastikan PRD.md serta todo.md berada di root repositori.

**Kriteria selesai:** Seluruh AC-01 sampai AC-12 terpenuhi dan hasil pengujian tercatat.

## Definition of Done

Setiap task hanya boleh dicentang setelah implementasi dan pengujian terkait berhasil. Aplikasi harus mematuhi PRD, MVC, OCP, LSP, SRP dan Defensive Programming. Tidak ada perluasan ruang lingkup berupa login, CRUD film, jadwal tayang, pemilihan kursi, pembayaran aktual atau database.
