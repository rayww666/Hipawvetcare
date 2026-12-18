package com.mycompany.hipawvetcare.model;

import java.time.LocalDateTime;

/**
 *
 * @author LEGION
 */
public class Pesan {

    private final int idPesan;
    private final int idPercakapan;
    private final int idPengirim;
    private final String namaPengirim;
    private final String tipePengirim;
    private final String isiPesan;
    private final LocalDateTime waktuKirim;

    public Pesan(
            int idPesan,
            int idPercakapan,
            int idPengirim,
            String namaPengirim,
            String tipePengirim,
            String isiPesan,
            LocalDateTime waktuKirim) {
        this.idPesan = idPesan;
        this.idPercakapan = idPercakapan;
        this.idPengirim = idPengirim;
        this.namaPengirim = namaPengirim;
        this.tipePengirim = tipePengirim;
        this.isiPesan = isiPesan;
        this.waktuKirim = waktuKirim;
    }

    public int getIdPesan() {
        return idPesan;
    }

    public int getIdPercakapan() {
        return idPercakapan;
    }

    public int getIdPengirim() {
        return idPengirim;
    }

    public String getNamaPengirim() {
        return namaPengirim;
    }

    public String getTipePengirim() {
        return tipePengirim;
    }

    public String getIsiPesan() {
        return isiPesan;
    }

    public LocalDateTime getWaktuKirim() {
        return waktuKirim;
    }
}
