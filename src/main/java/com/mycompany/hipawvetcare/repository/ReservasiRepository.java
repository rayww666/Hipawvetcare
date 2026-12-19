/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.Reservasi;
import com.mycompany.hipawvetcare.model.StatusReservasi;
import com.mycompany.hipawvetcare.model.ReservasiView;
import com.mycompany.hipawvetcare.config.IConnectionProvider;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

/**
 *
 * @author Ray Wishnu
 */
public class ReservasiRepository implements IReservasiRepository {

    private final IConnectionProvider connectionProvider;

    public ReservasiRepository(IConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    @Override
    public boolean createReservasi(Reservasi reservasi) throws SQLException {
        String sql = "INSERT INTO reservasi(idUser, idHewan, idLayanan,"
                + "tanggalReservasi, jamReservasi, statusReservasi, tanggalDibuat)"
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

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

    @Override
    public List<Reservasi> getReservasiByUserId(int idUser) throws SQLException {
        String sql = "SELECT * FROM reservasi WHERE idUser = ?";

        List<Reservasi> reservasiList = new ArrayList<>();

        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idUser);

            try (ResultSet rs = stmt.executeQuery();) {

                while (rs.next()) {
                    Reservasi reservasi = new Reservasi(
                            rs.getInt("idReservasi"),
                            rs.getInt("idUser"),
                            rs.getInt("idHewan"),
                            rs.getInt("idLayanan"),
                            rs.getDate("tanggalReservasi").toLocalDate(),
                            rs.getTime("jamReservasi").toLocalTime(),
                            StatusReservasi.valueOf(rs.getString("statusReservasi")),
                            rs.getTimestamp("tanggalDibuat").toLocalDateTime()
                    );
                    reservasiList.add(reservasi);
                }
            }
        }

        return reservasiList;
    }

    @Override
    public List<ReservasiView> getReservasiViewByUserId(int idUser) throws SQLException {

        String sql = "SELECT h.nama AS namaHewan, "
                + "r.idReservasi, "
                + "r.tanggalReservasi, r.jamReservasi, "
                + "l.namaLayanan "
                + "FROM reservasi r "
                + "JOIN animals h ON r.idHewan = h.idHewan "
                + "JOIN layanan l ON r.idLayanan = l.idLayanan "
                + "WHERE r.idUser = ? "
                + "AND r.statusReservasi != ?";

        List<ReservasiView> reservasiList = new ArrayList<>();

        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idUser);
            stmt.setString(2, StatusReservasi.DIBATALKAN.name());

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    ReservasiView reservasi = new ReservasiView(
                            rs.getInt("idReservasi"),
                            rs.getString("namaHewan"),
                            rs.getDate("tanggalReservasi").toLocalDate(),
                            rs.getTime("jamReservasi").toLocalTime(),
                            rs.getString("namaLayanan")
                    );

                    reservasiList.add(reservasi);
                }
            }
        }

        return reservasiList;
    }

    @Override
    public boolean rescheduleReservasi(int idReservasi, LocalDate tanggalBaru, LocalTime jamBaru) throws SQLException {
        String sql = "UPDATE reservasi "
                + "SET tanggalReservasi = ?, jamReservasi = ? "
                + "WHERE idReservasi = ?";

        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, java.sql.Date.valueOf(tanggalBaru));
            stmt.setTime(2, java.sql.Time.valueOf(jamBaru));
            stmt.setInt(3, idReservasi);

            int rowsUpdated = stmt.executeUpdate();

            return rowsUpdated > 0;
        }
    }

    @Override
    public boolean cancelReservation(int idReservasi) throws SQLException {
        String sql = "UPDATE reservasi "
                + "SET statusReservasi = ? "
                + "WHERE idReservasi = ? ";

        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, StatusReservasi.DIBATALKAN.name());
            stmt.setInt(2, idReservasi);

            int rowsUpdated = stmt.executeUpdate();

            return rowsUpdated > 0;
        }
    }

    @Override
    public List<LocalTime> getBookedTimesByDate(LocalDate tanggalReservasi, int idReservasi) throws SQLException {
        String sql = "SELECT jamReservasi FROM reservasi "
                + "WHERE tanggalReservasi = ? "
                + "AND statusReservasi <> 'DIBATALKAN' "
                + "AND idReservasi <> ? ";

        List<LocalTime> bookedTimes = new ArrayList<>();

        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, Date.valueOf(tanggalReservasi));
            stmt.setInt(2, idReservasi);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    LocalTime bookedTime = rs.getTime("jamReservasi").toLocalTime();

                    bookedTimes.add(bookedTime);
                }
            }
        }

        return bookedTimes;

    }
}
