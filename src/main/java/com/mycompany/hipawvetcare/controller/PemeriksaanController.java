     /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.controller;

import com.mycompany.hipawvetcare.model.AgendaItem;
import com.mycompany.hipawvetcare.model.Barang;
import com.mycompany.hipawvetcare.model.DataFormItemResep;
import com.mycompany.hipawvetcare.model.DataFormRekamMedis;
import com.mycompany.hipawvetcare.model.DetailPasien;
import com.mycompany.hipawvetcare.model.RekamMedis;
import com.mycompany.hipawvetcare.model.RingkasanPemeriksaan;
import com.mycompany.hipawvetcare.model.Resep;
import com.mycompany.hipawvetcare.model.RiwayatKunjungan;
import com.mycompany.hipawvetcare.model.User;
import com.mycompany.hipawvetcare.service.IAgendaAntreanService;
import com.mycompany.hipawvetcare.service.IIntegrationClient;
import com.mycompany.hipawvetcare.service.IRekamMedisService;
import com.mycompany.hipawvetcare.service.IResepService;
import com.mycompany.hipawvetcare.service.IRiwayatMedisService;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */
public class PemeriksaanController {
    private final IIntegrationClient integrationClient;
    private final IAgendaAntreanService agendaAntreanService;
    private final IRiwayatMedisService riwayatMedisService;
    private final IRekamMedisService rekamMedisService;
    private final IResepService resepService;

    public PemeriksaanController(IIntegrationClient integrationClient,
            IAgendaAntreanService agendaAntreanService,
            IRiwayatMedisService riwayatMedisService,
            IRekamMedisService rekamMedisService,
            IResepService resepService) {
        this.integrationClient = integrationClient;
        this.agendaAntreanService = agendaAntreanService;
        this.riwayatMedisService = riwayatMedisService;
        this.rekamMedisService = rekamMedisService;
        this.resepService = resepService;
    }

    public List<AgendaItem> bukaMenuAgenda(User petugas) throws SQLException {
        pastikanDiizinkan(petugas);
        return agendaAntreanService.getAgenda();
    }

    public Optional<DetailPasien> pilihPasien(int idReservasi, User petugas)
            throws SQLException {
        pastikanDiizinkan(petugas);
        return agendaAntreanService.kunciPasien(idReservasi, petugas.getIdUser());
    }

    public List<RiwayatKunjungan> getRiwayat(int idHewan, User petugas)
            throws SQLException {
        pastikanDiizinkan(petugas);
        return riwayatMedisService.ambilRiwayat(idHewan);
    }

    public Optional<RekamMedis> mulaiPeriksa(int idReservasi, User petugas)
            throws SQLException {
        pastikanDiizinkan(petugas);
        return rekamMedisService.siapkanForm(idReservasi, petugas.getIdUser());
    }

    public List<String> kirimData(DataFormRekamMedis dataForm, User petugas) {
        pastikanDiizinkan(petugas);
        return rekamMedisService.validasiKelengkapan(dataForm);
    }

    public boolean simpanRekamMedis(int idReservasi, DataFormRekamMedis dataForm, User petugas)
            throws SQLException {
        pastikanDiizinkan(petugas);
        return rekamMedisService.simpanDraf(idReservasi, petugas.getIdUser(), dataForm);
    }

    public Optional<Resep> bukaFormResep(int idRekamMedis, User petugas) throws SQLException {
        pastikanDiizinkan(petugas);
        return resepService.siapkanResep(idRekamMedis, petugas.getIdUser());
    }

    public List<Barang> cariObat(String kata, User petugas) throws SQLException {
        pastikanDiizinkan(petugas);
        return integrationClient.getDaftarObat(kata);
    }

    public List<String> tambahItem(int idRekamMedis, DataFormItemResep dataForm, User petugas)
            throws SQLException {
        pastikanDiizinkan(petugas);
        return resepService.tambahItem(idRekamMedis, petugas.getIdUser(), dataForm);
    }

    public Optional<Resep> selesaiInput(int idRekamMedis, User petugas) throws SQLException {
        pastikanDiizinkan(petugas);
        return resepService.tutupResep(idRekamMedis, petugas.getIdUser());
    }

    public Optional<RingkasanPemeriksaan> bukaRingkasan(int idReservasi, User petugas)
            throws SQLException {
        pastikanDiizinkan(petugas);
        Optional<RekamMedis> rekamMedis
                = rekamMedisService.siapkanForm(idReservasi, petugas.getIdUser());
        if (rekamMedis.isEmpty()) {
            return Optional.empty();
        }
        int idRekamMedis = rekamMedis.get().getIdRekamMedis();
        Resep resep = resepService.tutupResep(idRekamMedis, petugas.getIdUser())
                .orElseGet(() -> new Resep(0, idRekamMedis));
        return Optional.of(new RingkasanPemeriksaan(rekamMedis.get(), resep));
    }

    public List<String> selesaiPeriksa(int idRekamMedis, User petugas) throws SQLException {
        pastikanDiizinkan(petugas);
        return rekamMedisService.kunci(idRekamMedis, petugas.getIdUser());
    }

    private void pastikanDiizinkan(User petugas) {
        if (!integrationClient.cekHakAkses(petugas)) {
            throw new SecurityException("Akses ditolak");
        }
    }
}

