# Catatan Minggu 10: Design Pattern dan Testing


## Yang saya kerjakan
Saya mengisi dua bagian kode. Pertama, `AsetFactory.buat` (pola Factory) yang membuat `Ruang`, `Laptop`, atau `AlatLab` dari jenisnya. Atribut datang sebagai teks, jadi kapasitas saya ubah menjadi angka dan tingkat risiko menjadi enum, dan masukan yang salah ditolak dengan `IllegalArgumentException`. Kedua, `LayananDenda` (pola Strategy) yang menerima `AturanDenda` lewat konstruktor, menolak strategi null, dan meneruskan perhitungan denda ke strategi itu. Saya juga menulis tes sendiri di folder `mahasiswa`: `FactoryDanDendaTest` (6 tes) dan `PembatalanPeminjamanTest` (2 tes), sehingga bersama `BatasBentrokTest` dan `KeputusanMinggu09Test` totalnya 12 tes buatan sendiri. Saya juga melengkapi `docs/asumsi.md` dengan keputusan A-01 sampai A-09. Seluruh tes minggu 1 sampai 10 lulus (71 tes, tanpa kegagalan).

## Keputusan desain
- Factory sebagai satu pintu Pemanggil cukup menyebut jenis, kode, nama, dan atribut tanpa perlu tahu class konkretnya. Kalau nanti ada jenis aset baru, pembuatannya cukup ditambah di satu tempat.
- Validasi tidak ditulis ulang di Factory Kapasitas nol atau negatif dan teks kosong sudah ditolak oleh konstruktor `Ruang`, `Laptop`, dan `AlatLab`, jadi Factory hanya memeriksa hal yang menjadi tugasnya: jenis null, jumlah atribut, angka, dan nama enum.
- Strategy lewat konstruktor `LayananDenda` tidak membuat `DendaFlat` atau `DendaProgresif` sendiri. Aturan diberikan dari luar, sehingga cara menghitung denda bisa diganti tanpa mengubah `LayananDenda`. Ini contoh nyata OCP dan DIP yang saya tulis di `solid.md` minggu 6.
- Jumlah tes Panduan menulis minimal 8 tes buatan sendiri, tetapi tes dosen menghitung minimal 9 anotasi `@Test` di folder `mahasiswa`. Karena itu saya menulis 12 tes yang mencakup keputusan di `asumsi.md`: bentrok di batas waktu, kuota dan jadwal, rumus denda progresif, masukan Factory, dan pembatalan.
- Tes yang menurut saya paling penting, `BatasBentrokTest` karena kesalahan di batas waktu gampang terjadi dan tidak kelihatan tanpa tes, dan tes denda progresif karena denda menyangkut uang dan punya angka batas (7 hari dan 50%) yang tidak boleh berubah diam-diam. Alasan lengkapnya saya tulis di laporan.

## Kendala
Kendala saya ada pada syarat jumlah tes dan format `asumsi.md`. Panduan menulis minimal 8 tes buatan sendiri, tetapi tes dosen ternyata mensyaratkan minimal 9, jadi saya menambah tes sampai jumlahnya cukup. Saya juga sempat bingung dengan blok format di bagian atas `asumsi.md`. Ternyata itu hanya petunjuk dari dosen tentang cara menulis tiap entri (pertanyaan, keputusan, alasan, dampak ke kode, dan tes yang membuktikan), sehingga bagian itu dibiarkan dan yang saya isi adalah entri-entrinya. Setelah semuanya benar, seluruh tes lulus.

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: penjelasan pola Factory dan Strategy, kode `AsetFactory.buat` dan `LayananDenda`, draf tes `FactoryDanDendaTest` dan `PembatalanPeminjamanTest`, serta penyusunan entri `asumsi.md` (A-02 sampai A-09).
- Prompt utama: 
    - bagaimana cara menerapkan Strategy dan Factory.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: tidak, semua saya terima.
- Satu hal yang saya pahami lebih baik sekarang:  Dengan Strategy, cara menghitung denda bisa diganti tanpa mengubah `LayananDenda`, karena aturannya diberikan lewat konstruktor dan bukan dibuat di dalam class itu.
