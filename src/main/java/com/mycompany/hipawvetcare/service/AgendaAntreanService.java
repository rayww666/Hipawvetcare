/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.AgendaItem;
import com.mycompany.hipawvetcare.model.DetailPasien;
import com.mycompany.hipawvetcare.model.RekamMedis;
import com.mycompany.hipawvetcare.model.StatusReservasi;
import com.mycompany.hipawvetcare.repository.IRekamMedisRepository;
import java.sql.SQLException;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */
public class AgendaAntreanService implements IAgendaAntreanService {

    private final IIntegrationClient integrationClient;
    private final IRekamMedisRepository rekamMedisRepository;
    private final Clock clock;

    public AgendaAntreanService(IIntegrationClient integrationClient,
            IRekamMedisRepository rekamMedisRepository, Clock clock) {
        this.integrationClient = integrationClient;
        this.rekamMedisRepository = rekamMedisRepository;
        this.clock = clock;
    }

    @Override
    public List<AgendaItem> getAgenda() throws SQLException {
        return integrationClient.getAntrean(LocalDate.now(clock));
    }

    @Override
    public Optional<DetailPasien> kunciPasien(int idReservasi, int idTenagaMedis)
            throws SQLException {
        Optional<DetailPasien> detail = integrationClient.getDetail(idReservasi);
        if (detail.isEmpty() || !bolehDiperiksa(detail.get().getAgenda())) {
            return Optional.empty();
        }
        return pasienTerkunciUntuk(idReservasi, idTenagaMedis)
                ? detail
                : Optional.empty();
    }

    private boolean bolehDiperiksa(AgendaItem agenda) {
        StatusReservasi status = agenda.getStatusReservasi();
        return status == StatusReservasi.MENUNGGU || status == StatusReservasi.DIKONFIRMASI;
    }

    /**
     * Pasien belum punya rekam medis: buat draf baru atas nama petugas.
     * Pasien sudah punya draf: hanya petugas yang sama yang boleh melanjutkan.
     */
    private boolean pasienTerkunciUntuk(int idReservasi, int idTenagaMedis)
            throws SQLException {
        Optional<RekamMedis> rekamMedis = rekamMedisRepository.findByIdReservasi(idReservasi);
        if (rekamMedis.isPresent()) {
            return rekamMedis.get().getIdTenagaMedis() == idTenagaMedis
                    && !rekamMedis.get().isTerkunci();
        }
        RekamMedis draf = RekamMedis.mulai(idReservasi, idTenagaMedis, LocalDateTime.now(clock));
        return rekamMedisRepository.buatDraf(draf);
    }
}
