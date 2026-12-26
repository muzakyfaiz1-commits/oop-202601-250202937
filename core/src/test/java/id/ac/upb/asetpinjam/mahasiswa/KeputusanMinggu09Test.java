package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThatCode;

import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("week9")
class KeputusanMinggu09Test {

    private final Peminjam budi = new Peminjam("P1", "Budi");
    private final Peminjam ani = new Peminjam("P2", "Ani");
    private final Ruang ruang = new Ruang("R-01", "Ruang Rapat", 20);

    private Peminjaman pinjam(String id, Peminjam peminjam, id.ac.upb.asetpinjam.model.Aset aset,
            int jamMulai, int jamSelesai) {
        return new Peminjaman(id, peminjam, aset,
                LocalDateTime.of(2026, 1, 5, jamMulai, 0), LocalDateTime.of(2026, 1, 5, jamSelesai, 0));
    }

    @Test
    void pengajuanDitolakTidakMenempatiJadwal() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        Peminjaman pertama = pinjam("PJ1", budi, ruang, 9, 11);
        jadwal.ajukan(pertama);
        pertama.ubahStatus(StatusPeminjaman.DITOLAK);

        Peminjaman kedua = pinjam("PJ2", ani, ruang, 10, 12);
        assertThatCode(() -> jadwal.ajukan(kedua)).doesNotThrowAnyException();
    }

    @Test
    void pengajuanDibatalkanTidakMenempatiJadwal() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        Peminjaman pertama = pinjam("PJ1", budi, ruang, 9, 11);
        jadwal.ajukan(pertama);
        pertama.ubahStatus(StatusPeminjaman.DISETUJUI);
        pertama.ubahStatus(StatusPeminjaman.DIBATALKAN);

        Peminjaman kedua = pinjam("PJ2", ani, ruang, 10, 12);
        assertThatCode(() -> jadwal.ajukan(kedua)).doesNotThrowAnyException();
    }

    @Test
    void pengajuanDiajukanTidakDihitungDalamKuota() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        jadwal.ajukan(pinjam("PJ1", budi, new Laptop("L-1", "Laptop A", "i5 16GB", "INV-1"), 8, 9));

        Peminjaman lagi = pinjam("PJ2", budi, new Laptop("L-2", "Laptop B", "i7 16GB", "INV-2"), 8, 9);
        assertThatCode(() -> jadwal.ajukan(lagi)).doesNotThrowAnyException();
    }
}