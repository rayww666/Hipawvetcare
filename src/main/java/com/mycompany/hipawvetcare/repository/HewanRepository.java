/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.Hewan;
import com.mycompany.hipawvetcare.config.IConnectionProvider;

import java.util.List;
import java.util.ArrayList;
import java.sql.*;

/**
 *
 * @author Ray Wishnu
 */
public class HewanRepository implements IHewanRepository {

    private final IConnectionProvider connectionProvider;

    public HewanRepository(IConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    @Override
    public boolean addHewan(Hewan hewan) throws SQLException {
        String sql = "INSERT INTO animals (nama, jenis, ras, umur, idUser) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, hewan.getNama());
            stmt.setString(2, hewan.getJenis());
            stmt.setString(3, hewan.getRas());
            stmt.setInt(4, hewan.getUmur());
            stmt.setInt(5, hewan.getIdUser());

            int rowInserted = stmt.executeUpdate();

            return rowInserted > 0;
        }
    }

    @Override
    public List<Hewan> getHewanByUserId(int idUser) throws SQLException {
        String sql = "SELECT * FROM animals WHERE idUser = ?";

        List<Hewan> hewanList = new ArrayList<>();

        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idUser);

            try (ResultSet rs = stmt.executeQuery();) {

                while (rs.next()) {
                    Hewan hewan = new Hewan(
                            rs.getInt("idHewan"),
                            rs.getString("nama"),
                            rs.getString("jenis"),
                            rs.getString("ras"),
                            rs.getInt("umur"),
                            rs.getInt("idUser")
                    );
                    hewanList.add(hewan);
                }
            }
        }

        return hewanList;
    }

    @Override
    public boolean deleteHewan(int idHewan, int idUser) throws SQLException {

        String sql = "DELETE FROM animals WHERE idHewan = ? AND idUser = ?";

        try (
                Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idHewan);
            stmt.setInt(2, idUser);

            int rowsDeleted = stmt.executeUpdate();

            return rowsDeleted > 0;
        }
    }

    @Override
    public boolean hasReservations(int idHewan) throws SQLException {
        String sql = "SELECT EXISTS (SELECT 1 FROM reservasi WHERE idHewan = ?)";

        try (
                Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idHewan);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean(1);
                }
            }
        }

        return false;
    }

    @Override
    public boolean findHewan(String nama, int idUser) throws SQLException {
        String sql = "SELECT EXISTS (SELECT 1 FROM animals WHERE nama = ? AND idUser = ?)";

        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nama);
            stmt.setInt(2, idUser);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean(1);
                }
            }
        }

        return false;
    }
}
