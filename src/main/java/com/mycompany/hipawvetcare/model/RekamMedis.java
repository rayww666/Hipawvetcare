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
public class RekamMedis {
    private final int idRekamMedis;
    private final int idReservasi;
    private final int idTenagaMedis;
    private Double beratBadan;
    private String hasilPemeriksaan;
    private String diagnosis;
    private String catatanTindakan;
    private final LocalDateTime waktuMulai;
    private LocalDateTime waktuSelesai;
    private StatusRekam statusRekam;

    public RekamMedis(int idRekamMedis, int idReservasi, int idTenagaMedis,
            Double beratBadan, String hasilPemeriksaan, String diagnosis,
            String catatanTindakan, LocalDateTime waktuMulai,
            LocalDateTime waktuSelesai, StatusRekam statusRekam) {
        this.idRekamMedis = idRekamMedis;
        this.idReservasi = idReservasi;
        this.idTenagaMedis = idTenagaMedis;
        this.beratBadan = beratBadan;
        this.hasilPemeriksaan = hasilPemeriksaan;
        this.diagnosis = diagnosis;
        this.catatanTindakan = catatanTindakan;
        this.waktuMulai = waktuMulai;
        this.waktuSelesai = waktuSelesai;
        this.statusRekam = statusRekam;
    }

    public static RekamMedis mulai(int idReservasi, int idTenagaMedis,
            LocalDateTime waktuMulai) {
        return new RekamMedis(0, idReservasi, idTenagaMedis, null, null, null,
                null, waktuMulai, null, StatusRekam.DRAF);
    }

    public void isiPemeriksaan(Double beratBadan, String hasilPemeriksaan,
            String diagnosis, String catatanTindakan) {
        pastikanBelumTerkunci();
        this.beratBadan = beratBadan;
        this.hasilPemeriksaan = hasilPemeriksaan;
        this.diagnosis = diagnosis;
        this.catatanTindakan = catatanTindakan;
    }

    public boolean validasiKelengkapan() {
        return beratBadan != null && beratBadan > 0
                && adaIsi(hasilPemeriksaan)
                && adaIsi(diagnosis);
    }

    public void kunci(LocalDateTime waktuSelesai) {
        pastikanBelumTerkunci();
        if (!validasiKelengkapan()) {
            throw new IllegalStateException("Rekam medis belum lengkap");
        }
        if (waktuSelesai.isBefore(waktuMulai)) {
            throw new IllegalArgumentException(
                    "Waktu selesai tidak boleh sebelum waktu mulai");
        }
        this.waktuSelesai = waktuSelesai;
        this.statusRekam = StatusRekam.TERKUNCI;
    }

    public boolean isTerkunci() {
        return statusRekam == StatusRekam.TERKUNCI;
    }

    private void pastikanBelumTerkunci() {
        if (isTerkunci()) {
            throw new IllegalStateException("Rekam medis sudah terkunci");
        }
    }

    private static boolean adaIsi(String teks) {
        return teks != null && !teks.isBlank();
    }

    public int getIdRekamMedis() {
        return idRekamMedis;
    }

    public int getIdReservasi() {
        return idReservasi;
    }

    public int getIdTenagaMedis() {
        return idTenagaMedis;
    }

    public Double getBeratBadan() {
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

    public LocalDateTime getWaktuMulai() {
        return waktuMulai;
    }

    public LocalDateTime getWaktuSelesai() {
        return waktuSelesai;
    }

    public StatusRekam getStatusRekam() {
        return statusRekam;
    }
}
