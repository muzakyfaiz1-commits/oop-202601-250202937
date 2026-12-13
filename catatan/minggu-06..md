# Catatan Minggu 6: UML dan Solid


## Yang saya kerjakan
saya membuat dokumentasi dari kode yg sudah ada, yaitu Class Diagram, Sequence Diagram, dan penjelassan SOLID, semuanya di folder `docs/uml`. Class Diagram (`class-diagram.mmd` dan `.png`) memuat paket model, kontrak, katalog, denda, jadwal, exception, factory, dan dao, lengkap dengan atribut, method, visibility, relasi, dan multiplicity. Sequence Diagram (`sequence-pengajuan.mmd` dan `.png`) menggambarkan pengajuan peminjaman, dengan fragmen `alt` untuk skenario bentrok dan skenario sukses. Berkas `solid.md` menjelaskan dua prinsip SOLID yang terlihat di kode saya. Diagram saya tulis dengan Mermaid lalu saya render menjadi PNG lewat mermaid.live.



## Keputusan desain
- **Prinsip SOLID yang saya pilih:** Open/Closed Principle (OCP) dan Dependency Inversion Principle (DIP). OCP terlihat pada interface `AturanDenda` dengan `DendaFlat` dan `DendaProgresif`, serta pada `Aset.hitungDenda` yang abstract dan di-override oleh `Ruang`, `Laptop`, dan `AlatLab`, sehingga aturan atau jenis baru cukup ditambah sebagai class baru. DIP terlihat pada `JdbcPeminjamanDAO` yang menerima interface `AsetDAO` lewat konstruktor, bukan class konkret.
- **Diagram mengikuti kode saat ini, bukan kode yang dicita-citakan.** Method `Peminjaman.ubahStatus` dan `JadwalPeminjaman.ajukan` masih `TODO` (minggu 9), tetapi tetap saya gambar karena sudah ada di kode.
- **Sequence Diagram saya susun dari Javadoc `ajukan` dan aturan bisnis**, karena method-nya belum diimplementasikan. Urutan yang saya gambar: periksa bentrok dulu, lalu kuota laptop. Diagram ini perlu diperbarui setelah minggu 9 selesai.
- Saya memakai Mermaid karena berbasis teks, sehingga mudah diedit dan disimpan di repo bersama sumbernya.
## Kendala
- saya memiliki sedikit kendalan dalam membuat diagramnya dengan kode. dan mermaid memudahkan saya dalam membuat diagram dengan mudahh.

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: penjelasan konsep UML dan SOLID, penulisan teks Mermaid untuk Class Diagram dan Sequence Diagram berdasarkan kode yang saya tempelkan, dan draf `solid.md`.
- Prompt utama:
  - buatkan saya ilustrasi dari class-diagram dan sequence-pengajuan
  - bagaimana cara membuat diagram dengan kode di mermaid.

- Yang saya ubah atau tolak dari saran AI, dan alasannya: tidak ada, saya terima semua
- Satu hal yang saya pahami lebih baik sekarang: saya lebih paham dalam membuat sebuah diagram di mermaid.  
