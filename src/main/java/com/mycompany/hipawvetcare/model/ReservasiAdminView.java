package com.mycompany.hipawvetcare.model;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author LEGION
 */
public class ReservasiAdminView {

    private final int idReservasi;
    private final String namaPelanggan;
    private final String namaHewan;
    private final String jenisHewan;
    private final String namaLayanan;
    private final LocalDate tanggalReservasi;
    private final LocalTime jamReservasi;
    private final StatusReservasi statusReservasi;

    public ReservasiAdminView(
            int idReservasi,
            String namaPelanggan,
            String namaHewan,
            String jenisHewan,
            String namaLayanan,
            LocalDate tanggalReservasi,
            LocalTime jamReservasi,
            StatusReservasi statusReservasi) {
        this.idReservasi = idReservasi;
        this.namaPelanggan = namaPelanggan;
        this.namaHewan = namaHewan;
        this.jenisHewan = jenisHewan;
        this.namaLayanan = namaLayanan;
        this.tanggalReservasi = tanggalReservasi;
        this.jamReservasi = jamReservasi;
        this.statusReservasi = statusReservasi;
    }

    public int getIdReservasi() {
        return idReservasi;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getNamaHewan() {
        return namaHewan;
    }

    public String getJenisHewan() {
        return jenisHewan;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public LocalDate getTanggalReservasi() {
        return tanggalReservasi;
    }

    public LocalTime getJamReservasi() {
        return jamReservasi;
    }

    public StatusReservasi getStatusReservasi() {
        return statusReservasi;
    }
}
