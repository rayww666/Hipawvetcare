/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.model;

/**
 *
 * @author syahrilfarhan
 */
public class DataFormRekamMedis {

    private final String beratBadan;
    private final String hasilPemeriksaan;
    private final String diagnosis;
    private final String catatanTindakan;

    public DataFormRekamMedis(String beratBadan, String hasilPemeriksaan,
            String diagnosis, String catatanTindakan) {
        this.beratBadan = beratBadan;
        this.hasilPemeriksaan = hasilPemeriksaan;
        this.diagnosis = diagnosis;
        this.catatanTindakan = catatanTindakan;
    }

    public String getBeratBadan() {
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
