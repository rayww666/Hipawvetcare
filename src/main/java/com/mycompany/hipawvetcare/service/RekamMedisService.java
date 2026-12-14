/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.DataFormRekamMedis;
import com.mycompany.hipawvetcare.model.RekamMedis;
import com.mycompany.hipawvetcare.repository.IRekamMedisRepository;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */
public class RekamMedisService implements IRekamMedisService {

    private static final double BERAT_BADAN_MAKSIMAL = 1000;

    /** Angka dengan titik atau koma desimal, paling banyak dua angka di belakang koma. */
    private static final String POLA_BERAT_BADAN = "\\d{1,4}([.,]\\d{1,2})?";

    private final IRekamMedisRepository rekamMedisRepository;

    public RekamMedisService(IRekamMedisRepository rekamMedisRepository) {
        this.rekamMedisRepository = rekamMedisRepository;
    }

    @Override
    public Optional<RekamMedis> siapkanForm(int idReservasi, int idTenagaMedis)
            throws SQLException {
        return rekamMedisRepository.findByIdReservasi(idReservasi)
                .filter(rekamMedis -> rekamMedis.getIdTenagaMedis() == idTenagaMedis)
                .filter(rekamMedis -> !rekamMedis.isTerkunci());
    }

    @Override
    public List<String> validasiKelengkapan(DataFormRekamMedis dataForm) {
        List<String> kesalahan = new ArrayList<>();
        if (parseBeratBadan(dataForm.getBeratBadan()).isEmpty()) {
            kesalahan.add("Berat badan harus berupa angka lebih dari 0 dan paling banyak "
                    + (int) BERAT_BADAN_MAKSIMAL + " kg.");
        }
        if (kosong(dataForm.getHasilPemeriksaan())) {
            kesalahan.add("Hasil pemeriksaan wajib diisi.");
        }
        if (kosong(dataForm.getDiagnosis())) {
            kesalahan.add("Diagnosis wajib diisi.");
        }
        return kesalahan;
    }

    @Override
    public boolean simpanDraf(int idReservasi, int idTenagaMedis, DataFormRekamMedis dataForm)
            throws SQLException {
        List<String> kesalahan = validasiKelengkapan(dataForm);
        if (!kesalahan.isEmpty()) {
            throw new IllegalArgumentException(String.join("\n", kesalahan));
        }
        Optional<RekamMedis> draf = siapkanForm(idReservasi, idTenagaMedis);
        if (draf.isEmpty()) {
            return false;
        }
        RekamMedis rekamMedis = draf.get();
        rekamMedis.isiPemeriksaan(
                parseBeratBadan(dataForm.getBeratBadan()).orElseThrow(),
                dataForm.getHasilPemeriksaan().trim(),
                dataForm.getDiagnosis().trim(),
                kosong(dataForm.getCatatanTindakan()) ? null : dataForm.getCatatanTindakan().trim());
        return rekamMedisRepository.updateIsian(rekamMedis);
    }

    private Optional<Double> parseBeratBadan(String teks) {
        if (teks == null || !teks.trim().matches(POLA_BERAT_BADAN)) {
            return Optional.empty();
        }
        double nilai = Double.parseDouble(teks.trim().replace(',', '.'));
        return nilai > 0 && nilai <= BERAT_BADAN_MAKSIMAL ? Optional.of(nilai) : Optional.empty();
    }

    private boolean kosong(String teks) {
        return teks == null || teks.isBlank();
    }
}
