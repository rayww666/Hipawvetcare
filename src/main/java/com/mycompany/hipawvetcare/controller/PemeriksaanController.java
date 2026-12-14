/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.controller;

import com.mycompany.hipawvetcare.model.AgendaItem;
import com.mycompany.hipawvetcare.model.DetailPasien;
import com.mycompany.hipawvetcare.model.User;
import com.mycompany.hipawvetcare.service.IAgendaAntreanService;
import com.mycompany.hipawvetcare.service.IIntegrationClient;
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

    public PemeriksaanController(IIntegrationClient integrationClient,
            IAgendaAntreanService agendaAntreanService) {
        this.integrationClient = integrationClient;
        this.agendaAntreanService = agendaAntreanService;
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

    private void pastikanDiizinkan(User petugas) {
        if (!integrationClient.cekHakAkses(petugas)) {
            throw new SecurityException("Akses ditolak");
        }
    }
}
