/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.repository.IReservasiRepository;
import com.mycompany.hipawvetcare.model.Reservasi;

import java.sql.SQLException;

/**
 *
 * @author Ray Wishnu
 */
public class ReservasiService implements IReservasiService{

    private final IReservasiRepository reservasiRepository;

    public ReservasiService(IReservasiRepository reservasiRepository) {
        this.reservasiRepository = reservasiRepository;
    }

    public boolean createReservasi(Reservasi reservasi) throws SQLException {
        return reservasiRepository.createReservasi(reservasi);
    }
}
