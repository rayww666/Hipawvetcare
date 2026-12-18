/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.AgendaItem;
import com.mycompany.hipawvetcare.model.DetailPasien;
import com.mycompany.hipawvetcare.model.User;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */
public interface IIntegrationClient extends IInventarisClient {

    /** Dokter dan paramedis boleh mengakses modul pemeriksaan. */
    boolean cekHakAkses(User petugas);

    List<AgendaItem> getAntrean(LocalDate tanggal) throws SQLException;

    Optional<DetailPasien> getDetail(int idReservasi) throws SQLException;
}
