/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.config.IConnectionProvider;
import com.mycompany.hipawvetcare.model.AgendaItem;
import com.mycompany.hipawvetcare.model.Hewan;
import com.mycompany.hipawvetcare.model.StatusRekam;
import com.mycompany.hipawvetcare.model.StatusReservasi;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */

/**
 * Membaca antrean dokter dari tabel reservasi, animals, users, dan layanan
 * (tabel milik modul customer, hanya dibaca) serta rekam_medis.
 */
public class AntreanRepository implements IAntreanRepository {

    private static final String SELECT_AGENDA
            = "SELECT r.idReservasi, r.idHewan, r.tanggalReservasi, r.jamReservasi, "
            + "r.statusReservasi, h.nama AS namaHewan, h.jenis AS jenisHewan, "
            + "u.nama AS namaPemilik, l.namaLayanan, rm.idRekamMedis "
            + "FROM reservasi r "
            + "JOIN animals h ON h.idHewan = r.idHewan "
            + "JOIN users u ON u.idUser = r.idUser "
            + "JOIN layanan l ON l.idLayanan = r.idLayanan "
            + "LEFT JOIN rekam_medis rm ON rm.idReservasi = r.idReservasi ";

    private static final String FILTER_ANTREAN
            = "WHERE r.tanggalReservasi = ? AND r.statusReservasi IN (?, ?) "
            + "AND (rm.idRekamMedis IS NULL OR rm.statusRekam = ?) "
            + "ORDER BY r.jamReservasi";

    private static final String FILTER_BY_ID = "WHERE r.idReservasi = ?";

    private final IConnectionProvider db;

    public AntreanRepository(IConnectionProvider db) {
        this.db = db;
    }

    @Override
    public List<AgendaItem> getAntrean(LocalDate tanggal) throws SQLException {
        List<AgendaItem> antrean = new ArrayList<>();
        try (Connection conn = db.getConnection();
                PreparedStatement stmt = conn.prepareStatement(SELECT_AGENDA + FILTER_ANTREAN)) {
            stmt.setDate(1, Date.valueOf(tanggal));
            stmt.setString(2, StatusReservasi.MENUNGGU.name());
            stmt.setString(3, StatusReservasi.DIKONFIRMASI.name());
            stmt.setString(4, StatusRekam.DRAF.name());
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    antrean.add(mapAgendaItem(rs));
                }
            }
        }
        return antrean;
    }

    @Override
    public Optional<AgendaItem> findAgendaByIdReservasi(int idReservasi) throws SQLException {
        try (Connection conn = db.getConnection();
                PreparedStatement stmt = conn.prepareStatement(SELECT_AGENDA + FILTER_BY_ID)) {
            stmt.setInt(1, idReservasi);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? Optional.of(mapAgendaItem(rs)) : Optional.empty();
            }
        }
    }

    @Override
    public Optional<Hewan> findHewanById(int idHewan) throws SQLException {
        String sql = "SELECT * FROM animals WHERE idHewan = ?";
        try (Connection conn = db.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idHewan);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? Optional.of(mapHewan(rs)) : Optional.empty();
            }
        }
    }

    private AgendaItem mapAgendaItem(ResultSet rs) throws SQLException {
        rs.getInt("idRekamMedis");
        boolean sedangDiperiksa = !rs.wasNull();
        return new AgendaItem(
                rs.getInt("idReservasi"),
                rs.getInt("idHewan"),
                rs.getString("namaHewan"),
                rs.getString("jenisHewan"),
                rs.getString("namaPemilik"),
                rs.getString("namaLayanan"),
                rs.getDate("tanggalReservasi").toLocalDate(),
                rs.getTime("jamReservasi").toLocalTime(),
                StatusReservasi.valueOf(rs.getString("statusReservasi")),
                sedangDiperiksa
        );
    }

    private Hewan mapHewan(ResultSet rs) throws SQLException {
        return new Hewan(
                rs.getInt("idHewan"),
                rs.getString("nama"),
                rs.getString("jenis"),
                rs.getString("ras"),
                rs.getInt("umur"),
                rs.getInt("idUser")
        );
    }
}
