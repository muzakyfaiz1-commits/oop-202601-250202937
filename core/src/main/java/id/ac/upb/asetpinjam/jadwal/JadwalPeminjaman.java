package id.ac.upb.asetpinjam.jadwal;

import id.ac.upb.asetpinjam.exception.KuotaHabisException;
import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Jadwal peminjaman di memori.
 *
 * <p>Minggu 7: bentrok, semuaUrutMulai, perAset, hapus. Minggu 9: ajukan (melempar exception).
 * tambah() DISEDIAKAN dan sengaja TIDAK memeriksa apa pun.
 */
public class JadwalPeminjaman {

    private final List<Peminjaman> daftar = new ArrayList<>();
    private final int kuotaLaptop;

    public JadwalPeminjaman(int kuotaLaptop) {
        this.kuotaLaptop = kuotaLaptop;
    }

    protected int kuotaLaptop() {
        return kuotaLaptop;
    }

    protected List<Peminjaman> daftarMutable() {
        return daftar;
    }

    /** Menambah apa adanya tanpa pemeriksaan. */
    public void tambah(Peminjaman p) {
        daftar.add(p);
    }

    /**
     * True jika baru bentrok dengan peminjaman yang sudah ada untuk aset yang sama.
     * Peminjaman berstatus DITOLAK atau DIBATALKAN tidak menempati jadwal.
     */
    public boolean bentrok(Peminjaman baru) {
        for (Peminjaman ada : daftar) {
            if (ada.getStatus() == StatusPeminjaman.DITOLAK || ada.getStatus() == StatusPeminjaman.DIBATALKAN) {
                continue;
            }
            boolean asetSama = ada.getAset().getKode().equals(baru.getAset().getKode());
            boolean tumpangTindih = baru.getMulai().isBefore(ada.getSelesai())
                    && ada.getMulai().isBefore(baru.getSelesai());
            if (asetSama && tumpangTindih) {
                return true;
            }
        }
        return false;
    }

    /** Semua peminjaman, diurutkan menaik menurut waktu mulai. */
    public List<Peminjaman> semuaUrutMulai() {
        List<Peminjaman> hasil = new ArrayList<>(daftar);
        hasil.sort(Comparator.comparing(Peminjaman::getMulai));
        return hasil;
    }

    /** Peminjaman dikelompokkan menurut kode aset. */
    public Map<String, List<Peminjaman>> perAset() {
        Map<String, List<Peminjaman>> hasil = new LinkedHashMap<>();
        for (Peminjaman p : daftar) {
            hasil.computeIfAbsent(p.getAset().getKode(), kode -> new ArrayList<>()).add(p);
        }
        return hasil;
    }

    /** Hapus peminjaman berdasarkan id. True jika ada yang terhapus. */
    public boolean hapus(String id) {
        return daftar.removeIf(p -> p.getId().equals(id));
    }

    /**
     * Periksa lalu tambahkan. Bentrok: PeminjamanBentrokException. Peminjam sudah memegang
     * {@link #kuotaLaptop()} laptop yang aktif (DISETUJUI atau DIPINJAM) dan mengajukan laptop lagi:
     * KuotaHabisException. Jika gagal, jadwal tidak berubah.
     */
    public void ajukan(Peminjaman baru) {
        if (bentrok(baru)) {
            throw new PeminjamanBentrokException(baru.getAset().getKode());
        }
        boolean laptop = baru.getAset().getJenis() == JenisAset.LAPTOP;
        if (laptop && laptopAktif(baru.getPeminjam()) >= kuotaLaptop) {
            throw new KuotaHabisException(baru.getPeminjam().id(), kuotaLaptop);
        }
        daftar.add(baru);
    }

    /** Jumlah laptop berstatus DISETUJUI atau DIPINJAM milik peminjam itu. */
    private long laptopAktif(Peminjam peminjam) {
        return daftar.stream()
                .filter(p -> p.getPeminjam().id().equals(peminjam.id()))
                .filter(p -> p.getAset().getJenis() == JenisAset.LAPTOP)
                .filter(p -> p.getStatus() == StatusPeminjaman.DISETUJUI
                        || p.getStatus() == StatusPeminjaman.DIPINJAM)
                .count();
    }
}