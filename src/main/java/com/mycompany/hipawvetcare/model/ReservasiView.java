/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.model;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author Ray Wishnu
 */
public class ReservasiView {

    private final int idReservasi;
    private final String namaHewan;
    private LocalDate tanggalReservasi;
    private LocalTime jamReservasi;
    private final String namaLayanan;

    public ReservasiView(
            int idReservasi,
            String namaHewan,
            LocalDate tanggalReservasi,
            LocalTime jamReservasi,
            String namaLayanan
    ) {
        this.idReservasi = idReservasi;
        this.namaHewan = namaHewan;
        this.tanggalReservasi = tanggalReservasi;
        this.jamReservasi = jamReservasi;
        this.namaLayanan = namaLayanan;
    }

    public int getIdReservasi() {
        return idReservasi;
    }

    public String getNamaHewan() {
        return namaHewan;
    }

    public LocalDate getTanggalReservasi() {
        return tanggalReservasi;
    }

    public LocalTime getJamReservasi() {
        return jamReservasi;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public void setTanggalReservasi(LocalDate tanggalReservasi) {
        this.tanggalReservasi = tanggalReservasi;
    }

    public void setJamReservasi(LocalTime jamReservasi) {
        this.jamReservasi = jamReservasi;
    }
}
