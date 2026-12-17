/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.config.IConnectionProvider;
import com.mycompany.hipawvetcare.model.RekamMedis;
import com.mycompany.hipawvetcare.model.StatusRekam;
import com.mycompany.hipawvetcare.model.StatusReservasi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

/**
 *
 * @author syahrilfarhan
 */
public class PenyelesaianRepository implements IPenyelesaianRepository {

    private final IConnectionProvider db;

    public PenyelesaianRepository(IConnectionProvider db) {
        this.db = db;
    }

    @Override
    public boolean selesaikanPemeriksaan(RekamMedis rekamMedis) throws SQLException {
        try (Connection conn = db.getConnection()) {
            conn.setAutoCommit(false);
            try {
                if (kunciRekamMedis(conn, rekamMedis)
                        && selesaikanReservasi(conn, rekamMedis.getIdReservasi())) {
                    conn.commit();
                    return true;
                }
                conn.rollback();
                return false;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    private boolean kunciRekamMedis(Connection conn, RekamMedis rekamMedis) throws SQLException {
        String sql = "UPDATE rekam_medis SET waktuSelesai = ?, statusRekam = ? "
                + "WHERE idRekamMedis = ? AND statusRekam = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setTimestamp(1, Timestamp.valueOf(rekamMedis.getWaktuSelesai()));
            stmt.setString(2, StatusRekam.TERKUNCI.name());
            stmt.setInt(3, rekamMedis.getIdRekamMedis());
            stmt.setString(4, StatusRekam.DRAF.name());
            return stmt.executeUpdate() == 1;
        }
    }

    private boolean selesaikanReservasi(Connection conn, int idReservasi) throws SQLException {
        String sql = "UPDATE reservasi SET statusReservasi = ? "
                + "WHERE idReservasi = ? AND statusReservasi IN (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, StatusReservasi.SELESAI.name());
            stmt.setInt(2, idReservasi);
            stmt.setString(3, StatusReservasi.MENUNGGU.name());
            stmt.setString(4, StatusReservasi.DIKONFIRMASI.name());
            return stmt.executeUpdate() == 1;
        }
    }
}
