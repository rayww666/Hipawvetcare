/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.AgendaItem;
import com.mycompany.hipawvetcare.model.Hewan;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */
public interface IAntreanRepository {
    /** Reservasi pada tanggal tertentu yang masih menunggu atau sedang diperiksa. */
    List<AgendaItem> getAntrean(LocalDate tanggal) throws SQLException;

    Optional<AgendaItem> findAgendaByIdReservasi(int idReservasi) throws SQLException;

    Optional<Hewan> findHewanById(int idHewan) throws SQLException;
}
