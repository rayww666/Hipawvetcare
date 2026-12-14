/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.config.IConnectionProvider;
import com.mycompany.hipawvetcare.model.RekamMedis;
import com.mycompany.hipawvetcare.model.StatusRekam;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Timestamp;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */
public class RekamMedisRepository implements IRekamMedisRepository {

    /** Kode error MySQL untuk pelanggaran kunci UNIQUE. */
    private static final int KODE_DUPLIKAT = 1062;

    private final IConnectionProvider db;

    public RekamMedisRepository(IConnectionProvider db) {
        this.db = db;
    }

    @Override
    public Optional<RekamMedis> findByIdReservasi(int idReservasi) throws SQLException {
        String sql = "SELECT * FROM rekam_medis WHERE idReservasi = ?";
        try (Connection conn = db.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idReservasi);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? Optional.of(mapRekamMedis(rs)) : Optional.empty();
            }
        }
    }

    @Override
    public boolean buatDraf(RekamMedis rekamMedis) throws SQLException {
        String sql = "INSERT INTO rekam_medis (idReservasi, idTenagaMedis, waktuMulai, statusRekam) "
                + "VALUES (?, ?, ?, ?)";
        try (Connection conn = db.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, rekamMedis.getIdReservasi());
            stmt.setInt(2, rekamMedis.getIdTenagaMedis());
            stmt.setTimestamp(3, Timestamp.valueOf(rekamMedis.getWaktuMulai()));
            stmt.setString(4, rekamMedis.getStatusRekam().name());
            return stmt.executeUpdate() > 0;
        } catch (SQLIntegrityConstraintViolationException e) {
            if (e.getErrorCode() == KODE_DUPLIKAT) {
                return false;
            }
            throw e;
        }
    }

    private RekamMedis mapRekamMedis(ResultSet rs) throws SQLException {
        BigDecimal beratBadan = rs.getBigDecimal("beratBadan");
        Timestamp waktuSelesai = rs.getTimestamp("waktuSelesai");
        return new RekamMedis(
                rs.getInt("idRekamMedis"),
                rs.getInt("idReservasi"),
                rs.getInt("idTenagaMedis"),
                beratBadan == null ? null : beratBadan.doubleValue(),
                rs.getString("hasilPemeriksaan"),
                rs.getString("diagnosis"),
                rs.getString("catatanTindakan"),
                rs.getTimestamp("waktuMulai").toLocalDateTime(),
                waktuSelesai == null ? null : waktuSelesai.toLocalDateTime(),
                StatusRekam.valueOf(rs.getString("statusRekam"))
        );
    }
}
