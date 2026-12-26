package id.ac.upb.asetpinjam.exception;

/** Kuota peminjaman peminjam sudah habis. Pesan menyebut peminjam dan kuotanya. */
public class KuotaHabisException extends AsetPinjamException {

    public KuotaHabisException(String idPeminjam, int kuota) {
        super("Kuota peminjaman laptop habis untuk peminjam " + idPeminjam + " (kuota: " + kuota + ")");
    }
}