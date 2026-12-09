/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.controller;

import com.mycompany.hipawvetcare.service.IReservasiService;
import com.mycompany.hipawvetcare.model.Reservasi;

import java.sql.SQLException;

/**
 *
 * @author Ray Wishnu
 */
public class ReservasiController {
    
    private final IReservasiService reservasiService;

    public ReservasiController(IReservasiService reservasiService) {
        this.reservasiService = reservasiService;
    }

    public boolean createReservasi(Reservasi reservasi) throws SQLException {
        return reservasiService.createReservasi(reservasi);
    }
}
