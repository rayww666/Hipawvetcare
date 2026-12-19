/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.Reservasi;
import com.mycompany.hipawvetcare.model.ReservasiView;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.sql.SQLException;

/**
 *
 * @author Ray Wishnu
 */
public interface IReservasiRepository {

    boolean createReservasi(Reservasi reservasi) throws SQLException;

    List<Reservasi> getReservasiByUserId(int idUser) throws SQLException;

    List<ReservasiView> getReservasiViewByUserId(int idUser) throws SQLException;

    boolean rescheduleReservasi(int idReservasi, LocalDate tanggalBaru, LocalTime jamBaru) throws SQLException;
    
    boolean cancelReservation(int idReservasi) throws SQLException;
    
    List<LocalTime> getBookedTimesByDate(LocalDate tanggalReservasi, int idReservasi) throws SQLException;
}
