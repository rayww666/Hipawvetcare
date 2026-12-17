/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.DataFormItemResep;
import com.mycompany.hipawvetcare.model.ItemResep;
import com.mycompany.hipawvetcare.model.RekamMedis;
import com.mycompany.hipawvetcare.model.Resep;
import com.mycompany.hipawvetcare.model.TipeItemResep;
import com.mycompany.hipawvetcare.repository.IRekamMedisRepository;
import com.mycompany.hipawvetcare.repository.IResepRepository;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */
public class ResepService implements IResepService {

    private static final int DOSIS_MAKSIMAL_KARAKTER = 255;

    /** Angka dengan titik atau koma desimal, paling banyak dua angka di belakang koma. */
    private static final String POLA_JUMLAH = "\\d{1,6}([.,]\\d{1,2})?";

    private final IResepRepository resepRepository;
    private final IRekamMedisRepository rekamMedisRepository;
    private final IInventarisClient inventarisClient;

    public ResepService(IResepRepository resepRepository,
            IRekamMedisRepository rekamMedisRepository,
            IInventarisClient inventarisClient) {
        this.resepRepository = resepRepository;
        this.rekamMedisRepository = rekamMedisRepository;
        this.inventarisClient = inventarisClient;
    }

    @Override
    public Optional<Resep> siapkanResep(int idRekamMedis, int idTenagaMedis)
            throws SQLException {
        if (!rekamMedisBisaDiubah(idRekamMedis, idTenagaMedis)) {
            return Optional.empty();
        }
        Optional<Resep> resep = resepRepository.findByIdRekamMedis(idRekamMedis);
        if (resep.isPresent()) {
            return resep;
        }
        resepRepository.buatResep(idRekamMedis);
        return resepRepository.findByIdRekamMedis(idRekamMedis);
    }

    @Override
    public List<String> tambahItem(int idRekamMedis, int idTenagaMedis,
            DataFormItemResep dataForm) throws SQLException {
        List<String> kesalahan = validasiForm(dataForm);
        if (!kesalahan.isEmpty()) {
            return kesalahan;
        }
        Optional<Resep> resep = siapkanResep(idRekamMedis, idTenagaMedis);
        if (resep.isEmpty()) {
            return List.of("Resep tidak dapat diubah. Rekam medis sudah dikunci atau bukan milik Anda.");
        }
        ItemResep item = new ItemResep(0, resep.get().getIdResep(), TipeItemResep.TUNGGAL,
                dataForm.getIdBarang(), parseJumlah(dataForm.getJumlah()),
                dataForm.getDosisAturanPakai().trim());
        if (!item.validasi() || !resepRepository.tambahItem(item)) {
            return List.of("Item resep gagal disimpan.");
        }
        return List.of();
    }

    @Override
    public Optional<Resep> tutupResep(int idRekamMedis, int idTenagaMedis)
            throws SQLException {
        if (!rekamMedisBisaDiubah(idRekamMedis, idTenagaMedis)) {
            return Optional.empty();
        }
        return Optional.of(resepRepository.findByIdRekamMedis(idRekamMedis)
                .orElseGet(() -> new Resep(0, idRekamMedis)));
    }

    private List<String> validasiForm(DataFormItemResep dataForm) throws SQLException {
        List<String> kesalahan = new ArrayList<>();
        if (dataForm.getIdBarang() <= 0
                || inventarisClient.getObat(dataForm.getIdBarang()).isEmpty()) {
            kesalahan.add("Pilih obat dari daftar terlebih dahulu.");
        }
        if (!jumlahSah(dataForm.getJumlah())) {
            kesalahan.add("Jumlah harus berupa angka lebih dari 0 (paling banyak dua desimal).");
        }
        String dosis = dataForm.getDosisAturanPakai();
        if (dosis == null || dosis.isBlank()) {
            kesalahan.add("Dosis / aturan pakai wajib diisi.");
        } else if (dosis.trim().length() > DOSIS_MAKSIMAL_KARAKTER) {
            kesalahan.add("Dosis / aturan pakai paling banyak " + DOSIS_MAKSIMAL_KARAKTER + " karakter.");
        }
        return kesalahan;
    }

    private boolean jumlahSah(String teks) {
        return teks != null
                && teks.trim().matches(POLA_JUMLAH)
                && parseJumlah(teks) > 0;
    }

    private double parseJumlah(String teks) {
        return Double.parseDouble(teks.trim().replace(',', '.'));
    }

    /** Rekam medis harus masih DRAF dan milik petugas yang bersangkutan. */
    private boolean rekamMedisBisaDiubah(int idRekamMedis, int idTenagaMedis)
            throws SQLException {
        Optional<RekamMedis> rekamMedis = rekamMedisRepository.findById(idRekamMedis);
        return rekamMedis.isPresent()
                && rekamMedis.get().getIdTenagaMedis() == idTenagaMedis
                && !rekamMedis.get().isTerkunci();
    }
}
