package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.TestSupport;
import id.ac.upb.asetpinjam.exception.StatusTidakSahException;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.StatusAset;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("week10")
class PembatalanPeminjamanTest {

    @Test
    void diajukanTidakBisaLangsungDibatalkan() {
        Peminjaman p = TestSupport.pinjam("PJ1", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 9, 11);

        assertThatThrownBy(() -> p.ubahStatus(StatusPeminjaman.DIBATALKAN))
                .isInstanceOf(StatusTidakSahException.class);
        assertThat(p.getStatus()).isEqualTo(StatusPeminjaman.DIAJUKAN);
    }

    @Test
    void pengajuanDisetujuiDibatalkanBilaAsetRusakSebelumSerahTerima() {
        Ruang ruang = TestSupport.ruang("R-1");
        Peminjaman p = TestSupport.pinjam("PJ1", TestSupport.peminjam("P1"), ruang, 9, 11);
        p.ubahStatus(StatusPeminjaman.DISETUJUI);

        ruang.setStatus(StatusAset.RUSAK);
        assertThat(ruang.bisaDipinjam()).isFalse();

        p.ubahStatus(StatusPeminjaman.DIBATALKAN);
        assertThat(p.getStatus()).isEqualTo(StatusPeminjaman.DIBATALKAN);
    }
}