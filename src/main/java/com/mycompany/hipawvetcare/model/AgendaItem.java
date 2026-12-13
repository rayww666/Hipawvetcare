/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.model;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author syahrilfarhan
 */
public class AgendaItem {
    private final int idReservasi;
    private final int idHewan;
    private final String namaHewan;
    private final String jenisHewan;
    private final String namaPemilik;
    private final String namaLayanan;
    private final LocalDate tanggalReservasi;
    private final LocalTime jamReservasi;
    private final StatusReservasi statusReservasi;
    private final boolean sedangDiperiksa;

    public AgendaItem(int idReservasi, int idHewan, String namaHewan,
            String jenisHewan, String namaPemilik, String namaLayanan,
            LocalDate tanggalReservasi, LocalTime jamReservasi,
            StatusReservasi statusReservasi, boolean sedangDiperiksa) {
        this.idReservasi = idReservasi;
        this.idHewan = idHewan;
        this.namaHewan = namaHewan;
        this.jenisHewan = jenisHewan;
        this.namaPemilik = namaPemilik;
        this.namaLayanan = namaLayanan;
        this.tanggalReservasi = tanggalReservasi;
        this.jamReservasi = jamReservasi;
        this.statusReservasi = statusReservasi;
        this.sedangDiperiksa = sedangDiperiksa;
    }

    public int getIdReservasi() {
        return idReservasi;
    }

    public int getIdHewan() {
        return idHewan;
    }

    public String getNamaHewan() {
        return namaHewan;
    }

    public String getJenisHewan() {
        return jenisHewan;
    }

    public String getNamaPemilik() {
        return namaPemilik;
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

    public boolean isSedangDiperiksa() {
        return sedangDiperiksa;
    }
}
