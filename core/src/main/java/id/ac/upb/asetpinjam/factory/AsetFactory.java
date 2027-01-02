package id.ac.upb.asetpinjam.factory;

import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

/** Minggu 10: pola Factory. Satu pintu untuk membuat aset dari jenisnya. */
public final class AsetFactory {

    private AsetFactory() {
    }

    /**
     * Buat aset sesuai jenis. Urutan atribut:
     * RUANG    : [kapasitas]
     * LAPTOP   : [spesifikasi, nomorInventaris]
     * ALAT_LAB : [laboratorium, tingkatRisiko (nama enum TingkatRisiko)]
     * Jumlah atribut salah, angka tidak valid, atau jenis null: IllegalArgumentException.
     */
    public static Aset buat(JenisAset jenis, String kode, String nama, String... atribut) {
        if (jenis == null) {
            throw new IllegalArgumentException("jenis aset tidak boleh null");
        }
        String[] data = (atribut == null) ? new String[0] : atribut;
        return switch (jenis) {
            case RUANG -> {
                periksaJumlah(jenis, data, 1);
                yield new Ruang(kode, nama, ubahKeKapasitas(data[0]));
            }
            case LAPTOP -> {
                periksaJumlah(jenis, data, 2);
                yield new Laptop(kode, nama, data[0], data[1]);
            }
            case ALAT_LAB -> {
                periksaJumlah(jenis, data, 2);
                yield new AlatLab(kode, nama, data[0], ubahKeRisiko(data[1]));
            }
        };
    }

    private static void periksaJumlah(JenisAset jenis, String[] data, int diharapkan) {
        if (data.length != diharapkan) {
            throw new IllegalArgumentException(
                    "jenis " + jenis + " membutuhkan " + diharapkan + " atribut, tetapi diberi " + data.length);
        }
    }

    private static int ubahKeKapasitas(String teks) {
        if (teks == null) {
            throw new IllegalArgumentException("kapasitas tidak boleh null");
        }
        try {
            return Integer.parseInt(teks.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("kapasitas harus berupa angka bulat: " + teks, e);
        }
    }

    private static TingkatRisiko ubahKeRisiko(String teks) {
        if (teks == null) {
            throw new IllegalArgumentException("tingkat risiko tidak boleh null");
        }
        try {
            return TingkatRisiko.valueOf(teks.trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "tingkat risiko tidak dikenal: " + teks + " (pilihan: RENDAH, SEDANG, TINGGI)", e);
        }
    }
}