package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.ReservasiAdminView;
import com.mycompany.hipawvetcare.model.StatusReservasi;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 *
 * @author LEGION
 */
public interface IAdminReservasiService {

    List<ReservasiAdminView> getReservasi(LocalDate tanggal, StatusReservasi status, String keyword) throws SQLException;

    boolean checkInPasien(ReservasiAdminView reservasi) throws SQLException;

    boolean updateStatusReservasi(int idReservasi, StatusReservasi statusBaru) throws SQLException;

    boolean rescheduleReservasi(int idReservasi, LocalDate tanggalBaru, LocalTime jamBaru) throws SQLException;
}
