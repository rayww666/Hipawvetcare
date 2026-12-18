package com.mycompany.hipawvetcare.model;

import java.time.LocalDateTime;

/**
 *
 * @author LEGION
 */
public class Percakapan {

    private final int idPercakapan;
    private final int idPelanggan;
    private final String namaPelanggan;
    private final LocalDateTime waktuDibuat;
    private String statusPercakapan;

    public Percakapan(
            int idPercakapan,
            int idPelanggan,
            String namaPelanggan,
            LocalDateTime waktuDibuat,
            String statusPercakapan) {
        this.idPercakapan = idPercakapan;
        this.idPelanggan = idPelanggan;
        this.namaPelanggan = namaPelanggan;
        this.waktuDibuat = waktuDibuat;
        this.statusPercakapan = statusPercakapan;
    }

    public int getIdPercakapan() {
        return idPercakapan;
    }

    public int getIdPelanggan() {
        return idPelanggan;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public LocalDateTime getWaktuDibuat() {
        return waktuDibuat;
    }

    public String getStatusPercakapan() {
        return statusPercakapan;
    }

    public void setStatusPercakapan(String statusPercakapan) {
        this.statusPercakapan = statusPercakapan;
    }
}
