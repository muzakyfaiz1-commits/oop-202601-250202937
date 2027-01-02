# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

```
## A-NN: judul singkat
- Pertanyaan: ...
- Keputusan: ...
- Alasan: ...
- Dampak ke kode: ... (kelas/metode)
- Tes yang membuktikan: ... (nama tes di folder mahasiswa/)
```

## Aturan ambigu dari docs/aturan-bisnis.md

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: tidak bentrok. Hanya rentang yang benar-benar tumpang tindih yang dianggap bentrok.
- Alasan: aset sudah kembali tepat saat peminjam berikutnya memakainya.
- Dampak ke kode: `JadwalPeminjaman.bentrok` memakai perbandingan ketat (`isBefore`), sehingga waktu selesai yang sama dengan waktu mulai tidak dihitung bentrok.
- Tes yang membuktikan: `BatasBentrokTest.selesaiSamaDenganMulaiTidakBentrok`

## A-02: keterlambatan yang bukan hari bulat
- Pertanyaan: bagaimana denda dihitung bila terlambat 1 menit atau 25 jam?
- Keputusan: keterlambatan dibulatkan ke atas ke hari penuh, jadi 1 menit dihitung 1 hari dan 25 jam dihitung 2 hari. Tidak terlambat sama sekali berarti 0 hari.
- Alasan: `hitungDenda` hanya mengenal hari bulat, dan pembulatan ke atas mencegah keterlambatan kecil lolos tanpa denda.
- Dampak ke kode: `Aset.hitungDenda(int)` menerima jumlah hari yang sudah dibulatkan. Konversi dari jam atau menit menjadi hari dilakukan oleh pemanggil dan belum ada di kelas mana pun saat ini.
- Tes yang membuktikan: belum ada tes untuk pembulatan karena kodenya belum dibuat. Sisi hari bulat dijaga oleh `FactoryDanDendaTest.dendaNolHariNolDanHariNegatifDitolak`.

## A-03: meminjam aset yang sama dua kali pada hari yang sama
- Pertanyaan: bolehkah satu peminjam meminjam aset yang sama dua kali pada hari yang sama?
- Keputusan: boleh, selama rentang waktunya tidak tumpang tindih. Tidak ada pembatasan tambahan.
- Alasan: aturan bentrok sudah melindungi aset, dan melarangnya berarti menolak pemakaian yang sah, misalnya satu sesi pagi dan satu sesi siang.
- Dampak ke kode: tidak ada aturan khusus di `JadwalPeminjaman.ajukan`. Yang berlaku hanya pemeriksaan bentrok.
- Tes yang membuktikan: `BatasBentrokTest.selesaiSamaDenganMulaiTidakBentrok` (peminjam dan aset yang sama, 09:00-11:00 lalu 11:00-13:00).

## A-04: biaya bila kondisi aset saat kembali lebih buruk
- Pertanyaan: siapa menanggung biaya bila kondisi aset saat kembali lebih buruk dan tidak ada saksi?
- Keputusan: peminjam menanggung biaya bila kondisi saat kembali lebih buruk daripada kondisi yang dicatat petugas saat serah terima. Catatan petugas menjadi acuan satu-satunya.
- Alasan: tanpa saksi, hanya catatan saat serah terima yang bisa dijadikan bukti kondisi awal.
- Dampak ke kode: kondisi aset disimpan lewat `Aset.setKondisi`. Perhitungan biaya kerusakan belum diimplementasikan.
- Tes yang membuktikan: belum ada, karena belum ada kode biaya kerusakan.

## A-05: aset rusak sebelum serah terima
- Pertanyaan: apa yang terjadi pada pengajuan yang sudah disetujui bila aset dinyatakan rusak sebelum serah terima?
- Keputusan: peminjaman berstatus DISETUJUI dibatalkan (DISETUJUI ke DIBATALKAN), dan aset ditandai RUSAK sehingga tidak bisa dipinjam.
- Alasan: aset yang rusak tidak bisa diserahkan, dan pembatalan membebaskan jadwalnya (lihat A-07).
- Dampak ke kode: `Peminjaman.ubahStatus` (perpindahan DISETUJUI ke DIBATALKAN sah), `Aset.setStatus`, dan `Aset.bisaDipinjam`.
- Tes yang membuktikan: `PembatalanPeminjamanTest.pengajuanDisetujuiDibatalkanBilaAsetRusakSebelumSerahTerima`

## A-06: pembatalan mendadak dan DIAJUKAN langsung DIBATALKAN
- Pertanyaan: apakah pembatalan mendadak (kurang dari 1 jam sebelum mulai) dikenai sanksi? Bolehkah DIAJUKAN langsung DIBATALKAN?
- Keputusan: pembatalan mendadak tidak dikenai sanksi dan sistem tidak memeriksa waktu pembatalan. DIAJUKAN tidak boleh langsung DIBATALKAN. Dari DIAJUKAN hanya bisa ke DISETUJUI atau DITOLAK, dan pembatalan hanya untuk peminjaman yang sudah DISETUJUI.
- Alasan: aturan pasti hanya mendefinisikan perpindahan DISETUJUI ke DIBATALKAN tanpa syarat waktu, dan sanksi pembatalan tidak disebut di aturan pasti, jadi tidak saya tambahkan.
- Dampak ke kode: tabel `Peminjaman.PERPINDAHAN_SAH`.
- Tes yang membuktikan: `PembatalanPeminjamanTest.diajukanTidakBisaLangsungDibatalkan`

## A-07: status yang menempati jadwal dan dihitung dalam kuota
- Pertanyaan: apakah peminjaman DITOLAK atau DIBATALKAN masih menempati jadwal? Apakah DIAJUKAN dihitung dalam kuota?
- Keputusan: DITOLAK dan DIBATALKAN tidak menempati jadwal. DIAJUKAN tidak dihitung dalam kuota laptop. Kuota hanya dihitung dari peminjaman berstatus DISETUJUI atau DIPINJAM (sesuai aturan pasti).
- Alasan: pengajuan yang ditolak atau dibatalkan tidak jadi memakai aset, jadi slot waktunya seharusnya bisa dipakai lagi.
- Dampak ke kode: `JadwalPeminjaman.bentrok` melewati peminjaman berstatus DITOLAK atau DIBATALKAN. `JadwalPeminjaman.ajukan` dan `laptopAktif` menghitung kuota dari DISETUJUI dan DIPINJAM saja.
- Tes yang membuktikan: `KeputusanMinggu09Test.pengajuanDitolakTidakMenempatiJadwal`, `KeputusanMinggu09Test.pengajuanDibatalkanTidakMenempatiJadwal`, dan `KeputusanMinggu09Test.pengajuanDiajukanTidakDihitungDalamKuota`.

## Asumsi lain

## A-08: rumus denda progresif
- Pertanyaan: bagaimana denda dihitung bila makin lama terlambat?
- Keputusan: 7 hari pertama sama dengan flat; setelah itu tiap hari kena tambahan 50% tarif flat.
- Alasan: saya ingin memberi keringanan di minggu pertama tapi menekan keterlambatan lama.
- Dampak ke kode: `DendaProgresif.hitung`
- Tes yang membuktikan: `FactoryDanDendaTest.dendaProgresifTujuhHariPertamaSamaDenganFlat` dan `FactoryDanDendaTest.dendaProgresifSetelahTujuhHariKenaTambahanLimaPuluhPersen` (juga tes dosen `Minggu05AbstraksiTest.dendaProgresifMemenuhiSyaratMinimal`).

## A-09: masukan pada AsetFactory
- Pertanyaan: bagaimana `AsetFactory.buat` memperlakukan atribut berupa teks?
- Keputusan: kapasitas harus berupa angka bulat positif, tingkat risiko harus persis salah satu nama enum (RENDAH, SEDANG, TINGGI), dan jumlah atribut harus tepat sesuai jenis. Selain itu, masukan ditolak dengan `IllegalArgumentException` dan pesan yang jelas. Spasi di tepi teks dibuang.
- Alasan: menolak masukan yang ambigu lebih aman daripada menebak maksud pengguna, dan pembuangan spasi konsisten dengan keputusan minggu 2 dan 3.
- Dampak ke kode: `AsetFactory.buat` beserta `ubahKeKapasitas` dan `ubahKeRisiko`.
- Tes yang membuktikan: `FactoryDanDendaTest.factoryMenolakKapasitasNolAtauNegatif` dan `FactoryDanDendaTest.factoryMenolakAtributBerlebih`.

## Minggu 2: normalisasi kode dan nama aset
Kode dan nama aset di-trim (spasi di awal dan akhir dibuang). Huruf besar-kecil tidak diubah.
Alasan: spasi di tepi hampir pasti salah ketik, sedangkan mengubah huruf besar-kecil bisa mengubah data asli dari pengguna.

## Minggu 3: pembagian field antara induk dan subclass
Kode, nama, status, dan kondisi tetap di `Aset` karena dimiliki semua jenis aset.
Kapasitas (Ruang), spesifikasi dan nomor inventaris (Laptop), serta laboratorium dan tingkat risiko (AlatLab) ditaruh di subclass karena hanya relevan untuk satu jenis aset.

## Minggu 3: normalisasi teks di subclass
Spesifikasi, nomor inventaris, dan laboratorium di-trim (spasi di awal dan akhir dibuang), konsisten dengan keputusan minggu 2. Huruf besar-kecil tidak diubah.