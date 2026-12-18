package com.mycompany.hipawvetcare.model;

import java.time.LocalDate;

/**
 *
 * @author LEGION
 */
public class Invoice {

    private final int idInvoice;
    private final int idReservasi;
    private final int idRekamMedis;
    private final String namaPelanggan;
    private final String namaHewan;
    private final String namaLayanan;
    private final LocalDate tanggalInvoice;
    private final int subtotalLayanan;
    private final int subtotalObat;
    private final int totalTagihan;
    private StatusPembayaran statusPembayaran;
    private final String diagnosis;

    public Invoice(
            int idInvoice,
            int idReservasi,
            int idRekamMedis,
            String namaPelanggan,
            String namaHewan,
            String namaLayanan,
            LocalDate tanggalInvoice,
            int subtotalLayanan,
            int subtotalObat,
            int totalTagihan,
            StatusPembayaran statusPembayaran,
            String diagnosis) {
        this.idInvoice = idInvoice;
        this.idReservasi = idReservasi;
        this.idRekamMedis = idRekamMedis;
        this.namaPelanggan = namaPelanggan;
        this.namaHewan = namaHewan;
        this.namaLayanan = namaLayanan;
        this.tanggalInvoice = tanggalInvoice;
        this.subtotalLayanan = subtotalLayanan;
        this.subtotalObat = subtotalObat;
        this.totalTagihan = totalTagihan;
        this.statusPembayaran = statusPembayaran;
        this.diagnosis = diagnosis;
    }

    public int getIdInvoice() {
        return idInvoice;
    }

    public int getIdReservasi() {
        return idReservasi;
    }

    public int getIdRekamMedis() {
        return idRekamMedis;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public String getNamaHewan() {
        return namaHewan;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public LocalDate getTanggalInvoice() {
        return tanggalInvoice;
    }

    public int getSubtotalLayanan() {
        return subtotalLayanan;
    }

    public int getSubtotalObat() {
        return subtotalObat;
    }

    public int getTotalTagihan() {
        return totalTagihan;
    }

    public StatusPembayaran getStatusPembayaran() {
        return statusPembayaran;
    }

    public void setStatusPembayaran(StatusPembayaran statusPembayaran) {
        this.statusPembayaran = statusPembayaran;
    }

    public String getDiagnosis() {
        return diagnosis;
    }
}
