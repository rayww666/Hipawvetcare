/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.config.IConnectionProvider;
import com.mycompany.hipawvetcare.model.RekamMedis;
import com.mycompany.hipawvetcare.model.RiwayatKunjungan;
import com.mycompany.hipawvetcare.model.StatusRekam;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */
public class RekamMedisRepository implements IRekamMedisRepository, IRiwayatMedisRepository {

    /** Kode error MySQL untuk pelanggaran kunci UNIQUE. */
    private static final int KODE_DUPLIKAT = 1062;

    private static final String SELECT_KUNJUNGAN
            = "SELECT rm.idRekamMedis, rm.waktuMulai, rm.beratBadan, rm.hasilPemeriksaan, "
            + "rm.diagnosis, rm.catatanTindakan, u.nama AS namaTenagaMedis, l.namaLayanan "
            + "FROM rekam_medis rm "
            + "JOIN reservasi r ON r.idReservasi = rm.idReservasi "
            + "JOIN users u ON u.idUser = rm.idTenagaMedis "
            + "JOIN layanan l ON l.idLayanan = r.idLayanan "
            + "WHERE r.idHewan = ? AND rm.statusRekam = ? "
            + "ORDER BY rm.waktuMulai DESC";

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
    public Optional<RekamMedis> findById(int idRekamMedis) throws SQLException {
        String sql = "SELECT * FROM rekam_medis WHERE idRekamMedis = ?";
        try (Connection conn = db.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idRekamMedis);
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

    @Override
    public boolean updateIsian(RekamMedis rekamMedis) throws SQLException {
        String sql = "UPDATE rekam_medis SET beratBadan = ?, hasilPemeriksaan = ?, "
                + "diagnosis = ?, catatanTindakan = ? "
                + "WHERE idRekamMedis = ? AND statusRekam = ?";
        try (Connection conn = db.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            Double beratBadan = rekamMedis.getBeratBadan();
            if (beratBadan == null) {
                stmt.setNull(1, Types.DECIMAL);
            } else {
                stmt.setBigDecimal(1, BigDecimal.valueOf(beratBadan));
            }
            stmt.setString(2, rekamMedis.getHasilPemeriksaan());
            stmt.setString(3, rekamMedis.getDiagnosis());
            stmt.setString(4, rekamMedis.getCatatanTindakan());
            stmt.setInt(5, rekamMedis.getIdRekamMedis());
            stmt.setString(6, StatusRekam.DRAF.name());
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public List<RiwayatKunjungan> cariKunjungan(int idHewan) throws SQLException {
        List<RiwayatKunjungan> kunjungan = new ArrayList<>();
        try (Connection conn = db.getConnection();
                PreparedStatement stmt = conn.prepareStatement(SELECT_KUNJUNGAN)) {
            stmt.setInt(1, idHewan);
            stmt.setString(2, StatusRekam.TERKUNCI.name());
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    kunjungan.add(mapRiwayatKunjungan(rs));
                }
            }
        }
        return kunjungan;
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

    private RiwayatKunjungan mapRiwayatKunjungan(ResultSet rs) throws SQLException {
        return new RiwayatKunjungan(
                rs.getInt("idRekamMedis"),
                rs.getTimestamp("waktuMulai").toLocalDateTime(),
                rs.getString("namaLayanan"),
                rs.getString("namaTenagaMedis"),
                rs.getBigDecimal("beratBadan").doubleValue(),
                rs.getString("hasilPemeriksaan"),
                rs.getString("diagnosis"),
                rs.getString("catatanTindakan")
        );
    }
}
