# Catatan Minggu 9: Exception Handling

## Yang saya kerjakan
Saya membuat tiga exception domain yang pesannya jelas, mengisi `Peminjaman.ubahStatus`, dan mengisi `JadwalPeminjaman.ajukan`. `PeminjamanBentrokException` memuat kode aset yang bentrok, `KuotaHabisException` memuat id peminjam dan angka kuotanya, dan `StatusTidakSahException` memuat status asal dan status tujuan. Method `ubahStatus` hanya memindahkan status kalau perpindahannya sah menurut `docs/aturan-bisnis.md`, dan kalau tidak sah ia melempar exception tanpa mengubah status. Method `ajukan` memeriksa bentrok dan kuota laptop lebih dulu, lalu baru menambahkan peminjaman ke jadwal. Saya juga menulis tes sendiri di `KeputusanMinggu09Test` untuk dua keputusan saya. Tes dosen `Minggu09ExceptionTest` dan tes saya lulus.

## Keputusan desain
- Aturan perpindahan status saya simpan sebagai tabel (`Map` dari status ke himpunan status tujuan yang sah), bukan deretan `if`. Status akhir cukup diberi himpunan kosong, dan aturan baru tinggal ditambah di tabel.
- Keadaan objek tetap konsisten saat gagal Di `ubahStatus`, status baru di-assign setelah pemeriksaan lolos. Di `ajukan`, semua pemeriksaan dilakukan sebelum `daftar.add`. Jadi kalau exception terlempar, status dan jadwal tidak berubah.
- Konstruktor exception diberi parameter (kode aset, id peminjam dan kuota, status asal dan tujuan) supaya pesannya memuat data yang jelas.
- Keputusan 1: DIAJUKAN tidak dihitung dalam kuota. Kuota laptop hanya dari peminjaman berstatus DISETUJUI atau DIPINJAM, sesuai aturan pasti.
- Keputusan 2: peminjaman DITOLAK atau DIBATALKAN tidak menempati jadwal, karena tidak jadi memakai aset sehingga slotnya bisa dipakai lagi. Karena itu `bentrok` saya ubah sedikit untuk melewati kedua status tersebut.
- Kedua keputusan dicatat di `docs/asumsi.md` dan dibuatkan tesnya di `KeputusanMinggu09Test`.

## Kendala
Kendala saya ada pada cara memasukkan kode. Tugas minggu ini menyentuh banyak berkas sekaligus, yaitu tiga exception, `Peminjaman`, dan `JadwalPeminjaman`, sehingga saya sempat bingung apakah semua kode harus diganti seluruhnya atau hanya bagian tertentu. Ternyata untuk lima berkas itu saya mengganti seluruh isinya, sedangkan `docs/asumsi.md` hanya saya tambahi entri baru di bagian bawah, dan tes buatan sendiri saya buat sebagai berkas baru di folder `mahasiswa`. Setelah semuanya dimasukkan dan disimpan, tes lulus.

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: penjelasan konsep exception domain dan konsistensi keadaan objek, serta kode tiga class exception, `Peminjaman.ubahStatus`, `JadwalPeminjaman.ajukan` (termasuk perubahan kecil di `bentrok`), dan contoh tes `KeputusanMinggu09Test`.
- Prompt utama: jelaskan kepada saya tugas minggu 9 tentang exception handling.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: semua saya terima
- Satu hal yang saya pahami lebih baik sekarang:yg saya pahami di tugas minggu ini kalau suatu operasi bisa gagal, semua syaratnya harus diperiksa dulu sebelum data diubah, supaya objek tidak berada dalam keadaan setengah berubah.
