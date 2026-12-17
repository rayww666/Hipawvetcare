/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.AgendaItem;
import com.mycompany.hipawvetcare.model.Barang;
import com.mycompany.hipawvetcare.model.DetailPasien;
import com.mycompany.hipawvetcare.model.Hewan;
import com.mycompany.hipawvetcare.model.Role;
import com.mycompany.hipawvetcare.model.User;
import com.mycompany.hipawvetcare.repository.IAntreanRepository;
import com.mycompany.hipawvetcare.repository.IBarangRepository;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */
public class IntegrationClient implements IIntegrationClient {

    private final IAntreanRepository antreanRepository;
    private final IBarangRepository barangRepository;

    public IntegrationClient(IAntreanRepository antreanRepository,
            IBarangRepository barangRepository) {
        this.antreanRepository = antreanRepository;
        this.barangRepository = barangRepository;
    }

    @Override
    public boolean cekHakAkses(User petugas) {
        return petugas != null
                && (petugas.getRole() == Role.DOKTER || petugas.getRole() == Role.PARAMEDIC);
    }

    @Override
    public List<AgendaItem> getAntrean(LocalDate tanggal) throws SQLException {
        return antreanRepository.getAntrean(tanggal);
    }

    @Override
    public List<Barang> getDaftarObat(String kata) throws SQLException {
        return barangRepository.getDaftarObat(kata);
    }

    @Override
    public Optional<Barang> getObat(int idBarang) throws SQLException {
        return barangRepository.findObatById(idBarang);
    }

    @Override
    public Optional<DetailPasien> getDetail(int idReservasi) throws SQLException {
        Optional<AgendaItem> agenda = antreanRepository.findAgendaByIdReservasi(idReservasi);
        if (agenda.isEmpty()) {
            return Optional.empty();
        }
        Optional<Hewan> hewan = antreanRepository.findHewanById(agenda.get().getIdHewan());
        if (hewan.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(new DetailPasien(agenda.get(), hewan.get()));
    }
}
