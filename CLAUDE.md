# Project Context & Engineering Rules (CLAUDE.md)

## 1. Prinsip Desain (S.O.L.I.D.)

- **SRP (Single Responsibility Principle):** Satu class memiliki satu tanggung jawab utama. Pisahkan aturan bisnis, tampilan, dan penyimpanan. Model Order tidak boleh melakukan print, membaca input, atau mengatur menu.
- **OCP (Open/Closed Principle):** Gunakan abstract class atau interface untuk perilaku yang bervariasi. Implementasikan biaya admin melalui polimorfisme Cinema. Dilarang menggunakan instanceof atau percabangan berdasarkan tipe Cinema untuk menghitung biaya admin. Kelas baru tidak boleh mengubah logika perhitungan yang sudah ada.
- **LSP (Liskov Substitution Principle):** Semua subclass Cinema harus dapat menggantikan superclass tanpa melanggar kontrak validasi dan perhitungan.
- **ISP (Interface Segregation Principle):** Buat interface yang spesifik dan ramping jika diperlukan; jangan memaksa implementasi method yang tidak relevan.
- **DIP (Dependency Inversion Principle):** Modul tingkat tinggi bergantung pada abstraksi, bukan implementasi konkret. Hubungkan dependensi pada Main atau composition root; hindari abstraksi yang tidak diperlukan.

## 2. Pola Arsitektur (MVC)

- **Model:** Entity Cinema, StandardCinema, DeluxeCinema, PremiumCinema, MahasiswaCinema, Movie, dan Order; validasi domain dan perhitungan biaya. Pisahkan pengelolaan koleksi pesanan dari entity Order.
- **View:** OrderViewer atau komponen View terkait menangani input konsol, menu, daftar film, pesan error, struk, dan tampilan riwayat. Tidak menghitung biaya admin atau total pembayaran.
- **Controller:** OrderController mengatur alur pemesanan, menghubungkan Model dengan View, menangani kesalahan input, serta mengoordinasikan penyimpanan pesanan.
- **Main:** Entry point untuk merangkai dependensi dan menjalankan aplikasi; bukan tempat menumpuk logika bisnis.

## 3. Disiplin Clean Code & Defensive Programming

- **Naming:** Gunakan kata benda yang bermakna untuk class dan variabel, serta kata kerja untuk method. Gunakan PascalCase untuk class, camelCase untuk variabel dan method, dan UPPER_SNAKE_CASE untuk konstanta.
- **Function:** Maksimal 15 baris logika per method; targetkan 10–15 baris atau lebih pendek. Setiap method melakukan satu hal. Ekstrak method yang bermakna jika diperlukan.
- **Comments:** Hindari noise comments dan journal comments. Komentar hanya untuk menjelaskan alasan, kontrak, atau keputusan yang tidak jelas dari kode.
- **Defensive Programming:** Validasi seluruh input dan parameter dengan guard clauses dan exceptions yang sesuai. Harga harus positif, tidak null, dan finite; jumlah tiket harus berupa int positif. Validasi ID, referensi, pilihan menu, film, dan kelas.
- **Error handling:** Tangani exception yang relevan, tampilkan pesan yang jelas, dan ulangi hanya input yang salah. Pertahankan input yang valid. Jangan menyimpan pesanan gagal atau menyembunyikan exception.
- **Encapsulation:** Lindungi state internal, koleksi pesanan, dan objek Date yang mutable. Hindari duplikasi aturan bisnis dan magic numbers.
- **Security:** Jangan menyimpan kredensial atau API key secara hardcoded dalam kode sumber. Jangan menambahkan dependensi eksternal yang tidak diperlukan.

## 4. Alur Kerja Agen

1. **Explore:** Pada awal setiap sesi dan sebelum menulis kode, baca CLAUDE.md, PRD.md, dan todo.md. Periksa struktur repositori, implementasi, pengujian, serta status checklist yang aktual.
2. **Plan:** Pilih satu task yang belum selesai sesuai urutan dependensi di todo.md. Tentukan perubahan, file terkait, dan kriteria keberhasilan. Jika spesifikasi bertentangan atau tidak jelas, minta klarifikasi sebelum mengubah aturan bisnis.
3. **Implement:** Kerjakan hanya task yang sedang dipilih. Patuhi MVC, SOLID, Clean Code, dan Defensive Programming. Jangan menambah fitur di luar PRD atau melakukan refactoring yang tidak berkaitan.
4. **Verify:** Kompilasi dan jalankan pengujian yang relevan terhadap task tersebut, termasuk skenario normal dan input tidak valid. Periksa acceptance criteria dan prinsip desain. Jangan mengklaim pengujian lulus jika belum dijalankan.
5. **Update:** Centang task di todo.md hanya setelah implementasi dan verifikasi berhasil. Laporkan perubahan, hasil pengujian, serta kendala. Jika gagal, biarkan task belum dicentang dan jelaskan penyebabnya. Lanjutkan ke task lain hanya sesuai instruksi pengguna.

## 5. Konteks Khusus Cinema Booking System

- Bahasa: Java JDK 17+; aplikasi Console/CLI dengan arsitektur MVC.
- Menu utama: Pesan tiket, Lihat riwayat pemesanan, Keluar.
- Katalog film tetap; harga dasar tiket ditentukan oleh kelas, bukan input manual.

| Kelas | Harga dasar | Admin |
|---|---:|---:|
| Standard | Rp35.000 | 10% |
| Deluxe | Rp50.000 | 12% |
| Premium | Rp75.000 | 20% |
| Mahasiswa | Rp25.000 | 5% |

- Subtotal = harga dasar × jumlah tiket.
- Biaya admin = subtotal × persentase admin kelas melalui polimorfisme.
- Total pembayaran = subtotal + biaya admin.
- Simpan hanya pesanan valid, sekali per transaksi, menggunakan ArrayList selama sesi berjalan. Tidak ada database atau penyimpanan permanen.
- Struk merupakan ringkasan tagihan, bukan bukti pembayaran. Jangan menambah login, pembayaran, pemilihan kursi, atau verifikasi mahasiswa tanpa perubahan PRD yang disetujui.
- PRD.md adalah acuan kebutuhan dan acceptance criteria; todo.md adalah acuan urutan dan status pekerjaan; CLAUDE.md adalah acuan disiplin rekayasa dan alur kerja agen. Jika ditemukan konflik, laporkan kepada pengguna dan jangan mengubah spesifikasi secara sepihak.
