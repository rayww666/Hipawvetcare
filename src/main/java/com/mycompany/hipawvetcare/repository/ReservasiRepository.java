/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.config.DatabaseConnection;
import com.mycompany.hipawvetcare.model.Reservasi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author Ray Wishnu
 */
public class ReservasiRepository implements IReservasiRepository {

    public boolean createReservasi(Reservasi reservasi) throws SQLException {
        String sql = "INSERT INTO reservasi(idUser, idHewan, idLayanan,"
                + "tanggalReservasi, jamReservasi, statusReservasi, tanggalDibuat)"
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, reservasi.getIdUser());
            stmt.setInt(2, reservasi.getIdHewan());
            stmt.setInt(3, reservasi.getIdLayanan());
            stmt.setDate(4, java.sql.Date.valueOf(reservasi.getTanggalReservasi()));
            stmt.setTime(5, java.sql.Time.valueOf(reservasi.getJamReservasi()));
            stmt.setString(6, reservasi.getStatusReservasi().name());
            stmt.setTimestamp(7, java.sql.Timestamp.valueOf(reservasi.getTanggalDibuat()));

            int rowInserted = stmt.executeUpdate();

            return rowInserted > 0;
        }
    }
}
