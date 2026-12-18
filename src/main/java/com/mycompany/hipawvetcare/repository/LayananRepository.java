/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.Layanan;
import com.mycompany.hipawvetcare.config.IConnectionProvider;

import java.sql.Connection;
import java.sql.PreparedStatement;

import java.util.List;
import java.util.ArrayList;
import java.sql.SQLException;
import java.sql.ResultSet;

/**
 *
 * @author Ray Wishnu
 */
public class LayananRepository implements ILayananRepository {

    private final IConnectionProvider connectionProvider;

    public LayananRepository(IConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    @Override
    public boolean addLayanan(Layanan layanan) throws SQLException {
        String sql = "INSERT INTO layanan (namaLayanan, harga) VALUES (?, ?)";

        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, layanan.getNamaLayanan());
            stmt.setBigDecimal(2, layanan.getHarga());

            int rowInserted = stmt.executeUpdate();

            return rowInserted > 0;
        }
    }

    @Override
    public List<Layanan> getAllLayanan() throws SQLException {
        String sql = "SELECT * FROM layanan";

        List<Layanan> layananList = new ArrayList<>();

        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Layanan layanan = new Layanan(
                        rs.getInt("idLayanan"),
                        rs.getString("namaLayanan"),
                        rs.getBigDecimal("harga")
                );

                layananList.add(layanan);
            }
        }

        return layananList;
    }

    @Override
    public Layanan findByNamaLayanan(String namaLayanan) throws SQLException {
        String sql = "SELECT * FROM layanan WHERE namaLayanan = ?";

        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, namaLayanan);

            try (ResultSet rs = stmt.executeQuery();) {

                if (rs.next()) {
                    return new Layanan(
                            rs.getInt("idLayanan"),
                            rs.getString("namaLayanan"),
                            rs.getBigDecimal("harga")
                    );
                }
            }
        }

        return null;
    }

}
