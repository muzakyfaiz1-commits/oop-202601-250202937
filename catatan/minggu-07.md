# Catatan Minggu NN: Koleksi


## Yang saya kerjakan
Saya mengisi empat method di `JadwalPeminjaman`: `bentrok`, `semuaUrutMulai`, `perAset`, dan `hapus`. `bentrok` memeriksa apakah peminjaman baru tumpang tindih waktunya dengan peminjaman lain pada aset yang sama. `semuaUrutMulai` mengembalikan semua peminjaman yang diurutkan menaik menurut waktu mulai dengan `Comparator`. `perAset` mengelompokkan peminjaman menurut kode aset ke dalam `Map`, dan `hapus` menghapus peminjaman berdasarkan id. Saya juga menulis tes sendiri di `BatasBentrokTest`. (ISI SENDIRI hasil tesnya, misalnya "Semua tes Minggu07JadwalTest dan BatasBentrokTest lulus.")

## Keputusan desain
- **Perilaku di batas waktu:** peminjaman yang selesai tepat saat peminjaman lain mulai pada aset yang sama saya anggap **tidak bentrok**, karena aset sudah kembali tepat saat peminjam berikutnya memakainya. Keputusan ini saya catat di `docs/asumsi.md` dan saya tulis tesnya di `mahasiswa/BatasBentrokTest.java`.
- **Struktur data internal:** saya hanya memakai satu `List<Peminjaman>` (`daftar`) sebagai penyimpanan utama. `Map` untuk `perAset` dibentuk saat method dipanggil, bukan disimpan terus-menerus. Alasannya, dengan satu struktur tidak ada dua struktur yang harus dijaga agar tetap sinkron saat data bertambah atau dihapus. Kekurangannya, `bentrok` dan `perAset` harus menelusuri seluruh daftar tiap kali dipanggil, sehingga melambat kalau datanya sangat banyak. Saya memakai `Map` untuk `perAset` karena pengelompokan menurut kode aset adalah pencarian berdasarkan kunci, dan `Set` tidak saya pakai karena tidak ada kebutuhan untuk menyaring duplikat. (UBAH kalau pilihan Anda berbeda.)
- `semuaUrutMulai` menyalin daftar sebelum mengurutkan, supaya urutan di dalam `daftar` tidak berubah.

## Kendala
Kendala saya adalah memahami konsep bentrok dan rentang waktunya. Awalnya saya bingung kapan dua peminjaman dianggap bentrok, apakah hanya kalau waktunya persis sama, atau juga kalau hanya sebagian yang tumpang tindih, atau kalau satu rentang berada di dalam rentang lain. Saya juga bingung dengan kasus batas waktu, yaitu peminjaman 09:00-11:00 dan 11:00-13:00, apakah dihitung bentrok atau tidak. Selain itu, saya perlu memahami bahwa bentrok hanya berlaku untuk aset yang sama, sedangkan aset berbeda tidak pernah bentrok.


## Penggunaan AI
- Alat yang dipakai: Calude
- Bagian yang dibantu AI: penjelasan konsep koleksi, `Comparator`, dan `computeIfAbsent`, serta kode empat method `JadwalPeminjaman` dan contoh tes `BatasBentrokTest`.
- Prompt utama: 
    -  kasus batas waktu nya itu, peminjaman di jam 9-11 dan di jam 11-1 siang itu di hitung bentok apa tidak?
    - terjadi bentrok itu ketika apa.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: tidak ada, semua saran saya ambil.
- Satu hal yang saya pahami lebih baik sekarang: yg saya lebih pahami saat ini, bentrok hanya terjadi ketika aset nya sama. sedangkan aset berbeda tidak terjadi bentrok.
