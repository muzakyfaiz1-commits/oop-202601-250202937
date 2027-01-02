package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.TestSupport;
import id.ac.upb.asetpinjam.denda.DendaFlat;
import id.ac.upb.asetpinjam.denda.DendaProgresif;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("week10")
class FactoryDanDendaTest {

    @Test
    void factoryMenolakKapasitasNolAtauNegatif() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "0"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "-5"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMenolakAtributBerlebih() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "80", "tambahan"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void multiplierDendaPerJenisAset() {
        long dasar = TestSupport.ruang("R-1").hitungDenda(3);
        assertThat(TestSupport.laptop("L-1").hitungDenda(3)).isEqualTo(dasar * 2);
        AlatLab alat = new AlatLab("T-1", "Alat", "Lab Fisika", TingkatRisiko.TINGGI);
        assertThat(alat.hitungDenda(3)).isEqualTo(dasar * 4);
    }

    @Test
    void dendaNolHariNolDanHariNegatifDitolak() {
        Ruang ruang = TestSupport.ruang("R-1");
        assertThat(ruang.hitungDenda(0)).isZero();
        assertThatThrownBy(() -> ruang.hitungDenda(-1)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void dendaProgresifTujuhHariPertamaSamaDenganFlat() {
        Ruang ruang = TestSupport.ruang("R-1");
        assertThat(new DendaProgresif().hitung(ruang, 7)).isEqualTo(new DendaFlat().hitung(ruang, 7));
    }

    @Test
    void dendaProgresifSetelahTujuhHariKenaTambahanLimaPuluhPersen() {
        Ruang ruang = TestSupport.ruang("R-1");
        long diharapkan = ruang.hitungDenda(10) + ruang.hitungDenda(3) / 2;
        assertThat(new DendaProgresif().hitung(ruang, 10)).isEqualTo(diharapkan);
    }
}