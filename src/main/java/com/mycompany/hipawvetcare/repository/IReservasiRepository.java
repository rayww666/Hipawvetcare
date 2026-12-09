/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.Reservasi;

import java.sql.SQLException;

/**
 *
 * @author Ray Wishnu
 */
public interface IReservasiRepository {
    
    boolean createReservasi(Reservasi reservasi) throws SQLException;
}
