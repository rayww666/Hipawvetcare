package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.config.DatabaseConnection;
import com.mycompany.hipawvetcare.model.ReservasiAdminView;
import com.mycompany.hipawvetcare.model.StatusReservasi;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author LEGION
 */
public class AdminReservasiRepository implements IAdminReservasiRepository {

    @Override
    public List<ReservasiAdminView> getReservasi(LocalDate tanggal, StatusReservasi status, String keyword) throws SQLException {
        StringBuilder sql = new StringBuilder(
                "SELECT r.idReservasi, u.nama AS namaPelanggan, h.nama AS namaHewan, "
                + "h.jenis AS jenisHewan, l.namaLayanan, r.tanggalReservasi, "
                + "r.jamReservasi, r.statusReservasi "
                + "FROM reservasi r "
                + "JOIN users u ON u.idUser = r.idUser "
                + "JOIN animals h ON h.idHewan = r.idHewan "
                + "JOIN layanan l ON l.idLayanan = r.idLayanan "
                + "WHERE 1=1 ");

        List<Object> params = new ArrayList<>();
        if (tanggal != null) {
            sql.append("AND r.tanggalReservasi = ? ");
            params.add(Date.valueOf(tanggal));
        }
        if (status != null) {
            sql.append("AND r.statusReservasi = ? ");
            params.add(status.name());
        }
        if (keyword != null && !keyword.isBlank()) {
            sql.append("AND (u.nama LIKE ? OR h.nama LIKE ?) ");
            String pola = "%" + keyword.trim() + "%";
            params.add(pola);
            params.add(pola);
        }
        sql.append("ORDER BY r.tanggalReservasi DESC, r.jamReservasi ASC");

        List<ReservasiAdminView> daftar = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new ReservasiAdminView(
                            rs.getInt("idReservasi"),
                            rs.getString("namaPelanggan"),
                            rs.getString("namaHewan"),
                            rs.getString("jenisHewan"),
                            rs.getString("namaLayanan"),
                            rs.getDate("tanggalReservasi").toLocalDate(),
                            rs.getTime("jamReservasi").toLocalTime(),
                            StatusReservasi.valueOf(rs.getString("statusReservasi"))
                    ));
                }
            }
        }
        return daftar;
    }

    @Override
    public boolean updateStatusReservasi(int idReservasi, StatusReservasi statusBaru) throws SQLException {
        String sql = "UPDATE reservasi SET statusReservasi = ? WHERE idReservasi = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, statusBaru.name());
            stmt.setInt(2, idReservasi);
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean rescheduleReservasi(int idReservasi, LocalDate tanggalBaru, LocalTime jamBaru) throws SQLException {
        String sql = "UPDATE reservasi SET tanggalReservasi = ?, jamReservasi = ? WHERE idReservasi = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(tanggalBaru));
            stmt.setTime(2, Time.valueOf(jamBaru));
            stmt.setInt(3, idReservasi);
            return stmt.executeUpdate() > 0;
        }
    }
}
