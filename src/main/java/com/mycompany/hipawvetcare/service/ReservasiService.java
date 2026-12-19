/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.repository.IReservasiRepository;
import com.mycompany.hipawvetcare.model.Reservasi;
import com.mycompany.hipawvetcare.model.ReservasiView;
import com.mycompany.hipawvetcare.model.StatusReservasi;

import java.util.List;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

/**
 *
 * @author Ray Wishnu
 */
public class ReservasiService implements IReservasiService {

    private final IReservasiRepository reservasiRepository;

    public ReservasiService(IReservasiRepository reservasiRepository) {
        this.reservasiRepository = reservasiRepository;
    }

    @Override
    public boolean createReservasi(int idUser, int idHewan, int idLayanan, LocalDate tanggalReservasi, LocalTime jamReservasi) throws SQLException {

        List<LocalTime> bookedTimes
                = reservasiRepository.getBookedTimesByDate(
                        tanggalReservasi, 0
                );

        if (bookedTimes.contains(jamReservasi)) {
            return false;
        }

        Reservasi reservasi = new Reservasi(
                0,
                idUser,
                idHewan,
                idLayanan,
                tanggalReservasi,
                jamReservasi,
                StatusReservasi.MENUNGGU,
                LocalDateTime.now()
        );
        return reservasiRepository.createReservasi(reservasi);
    }

    @Override
    public List<Reservasi> getReservasiByUserId(int idUser) throws SQLException {
        return reservasiRepository.getReservasiByUserId(idUser);
    }

    @Override
    public List<ReservasiView> getReservasiViewByUserId(int idUser) throws SQLException {
        return reservasiRepository.getReservasiViewByUserId(idUser);
    }

    @Override
    public boolean rescheduleReservasi(int idReservasi, LocalDate tanggalBaru, LocalTime jamBaru) throws SQLException {

        List<LocalTime> bookedTimes
                = reservasiRepository.getBookedTimesByDate(
                        tanggalBaru, idReservasi
                );

        if (bookedTimes.contains(jamBaru)) {
            return false;
        }
        return reservasiRepository.rescheduleReservasi(idReservasi, tanggalBaru, jamBaru);
    }

    @Override
    public boolean cancelReservation(int idReservasi) throws SQLException {

        return reservasiRepository.cancelReservation(idReservasi);
    }

    @Override
    public List<LocalTime> getBookedTimesByDate(LocalDate tanggalReservasi, int idReservasi) throws SQLException {
        return reservasiRepository.getBookedTimesByDate(tanggalReservasi, idReservasi);
    }

}
