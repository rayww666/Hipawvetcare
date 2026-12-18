/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.model;

import java.time.LocalDateTime;

/**
 *
 * @author syahrilfarhan
 */
public class RiwayatKunjungan {

    private final int idRekamMedis;
    private final LocalDateTime tanggalPemeriksaan;
    private final String namaLayanan;
    private final String namaTenagaMedis;
    private final double beratBadan;
    private final String hasilPemeriksaan;
    private final String diagnosis;
    private final String catatanTindakan;

    public RiwayatKunjungan(int idRekamMedis, LocalDateTime tanggalPemeriksaan,
            String namaLayanan, String namaTenagaMedis, double beratBadan,
            String hasilPemeriksaan, String diagnosis, String catatanTindakan) {
        this.idRekamMedis = idRekamMedis;
        this.tanggalPemeriksaan = tanggalPemeriksaan;
        this.namaLayanan = namaLayanan;
        this.namaTenagaMedis = namaTenagaMedis;
        this.beratBadan = beratBadan;
        this.hasilPemeriksaan = hasilPemeriksaan;
        this.diagnosis = diagnosis;
        this.catatanTindakan = catatanTindakan;
    }

    public int getIdRekamMedis() {
        return idRekamMedis;
    }

    public LocalDateTime getTanggalPemeriksaan() {
        return tanggalPemeriksaan;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public String getNamaTenagaMedis() {
        return namaTenagaMedis;
    }

    public double getBeratBadan() {
        return beratBadan;
    }

    public String getHasilPemeriksaan() {
        return hasilPemeriksaan;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getCatatanTindakan() {
        return catatanTindakan;
    }
}
