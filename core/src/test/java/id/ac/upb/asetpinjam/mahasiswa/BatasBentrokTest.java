package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;

import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.Ruang;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class BatasBentrokTest {

    @Test
    void selesaiSamaDenganMulaiTidakBentrok() {
        Ruang ruang = new Ruang("R-01", "Ruang Rapat", 20);
        Peminjam peminjam = new Peminjam("P1", "Budi");
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        jadwal.tambah(new Peminjaman("PJ1", peminjam, ruang,
                LocalDateTime.of(2026, 1, 5, 9, 0), LocalDateTime.of(2026, 1, 5, 11, 0)));

        Peminjaman baru = new Peminjaman("PJ2", peminjam, ruang,
                LocalDateTime.of(2026, 1, 5, 11, 0), LocalDateTime.of(2026, 1, 5, 13, 0));

        assertThat(jadwal.bentrok(baru)).isFalse();
    }
}