/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.controller;

import com.mycompany.hipawvetcare.service.IReservasiService;
import com.mycompany.hipawvetcare.model.Reservasi;
import com.mycompany.hipawvetcare.model.ReservasiView;

import java.util.List;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author Ray Wishnu
 */
public class ReservasiController {

    private final IReservasiService reservasiService;

    public ReservasiController(IReservasiService reservasiService) {
        this.reservasiService = reservasiService;
    }

    public boolean createReservasi(int idUser, int idHewan, int idLayanan, LocalDate tanggalReservasi, LocalTime jamReservasi) throws SQLException {
        return reservasiService.createReservasi(
                idUser,
                idHewan,
                idLayanan,
                tanggalReservasi,
                jamReservasi
        );
    }

    public List<Reservasi> getReservasiByUserId(int idUser) throws SQLException {
        return reservasiService.getReservasiByUserId(idUser);
    }

    public List<ReservasiView> getReservasiViewByUserId(int idUser) throws SQLException {
        return reservasiService.getReservasiViewByUserId(idUser);
    }

    public boolean rescheduleReservasi(int idReservasi, LocalDate tanggalBaru, LocalTime jamBaru) throws SQLException {
        return reservasiService.rescheduleReservasi(idReservasi, tanggalBaru, jamBaru);
    }

    public boolean cancelReservation(int idReservasi) throws SQLException {
        return reservasiService.cancelReservation(idReservasi);
    }

    public List<LocalTime> getBookedTimesByDate(LocalDate tanggalReservasi, int idReservasi) throws SQLException {
        return reservasiService.getBookedTimesByDate(tanggalReservasi, idReservasi);
    }

}
