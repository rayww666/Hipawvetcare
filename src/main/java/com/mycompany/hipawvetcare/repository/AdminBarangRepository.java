package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.config.DatabaseConnection;
import com.mycompany.hipawvetcare.model.Barang;
import com.mycompany.hipawvetcare.model.KategoriBarang;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author LEGION
 */
public class AdminBarangRepository implements IAdminBarangRepository {

    @Override
    public List<Barang> getAllBarang(String keyword) throws SQLException {
        String sql = "SELECT idBarang, namaBarang, kategoriBarang, stok, hargaSatuan "
                + "FROM barang WHERE namaBarang LIKE ? ORDER BY namaBarang ASC";
        List<Barang> daftar = new ArrayList<>();
        String cari = keyword == null ? "" : keyword.trim();
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + cari + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new Barang(
                            rs.getInt("idBarang"),
                            rs.getString("namaBarang"),
                            KategoriBarang.valueOf(rs.getString("kategoriBarang")),
                            rs.getBigDecimal("stok").doubleValue(),
                            rs.getInt("hargaSatuan")
                    ));
                }
            }
        }
        return daftar;
    }

    @Override
    public boolean addBarang(Barang barang) throws SQLException {
        String sql = "INSERT INTO barang (namaBarang, kategoriBarang, stok, hargaSatuan) "
                + "VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, barang.getNamaBarang());
            stmt.setString(2, barang.getKategoriBarang().name());
            stmt.setBigDecimal(3, BigDecimal.valueOf(barang.getStok()));
            stmt.setInt(4, barang.getHargaSatuan());
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean updateBarang(Barang barang) throws SQLException {
        String sql = "UPDATE barang SET namaBarang = ?, kategoriBarang = ?, stok = ?, hargaSatuan = ? "
                + "WHERE idBarang = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, barang.getNamaBarang());
            stmt.setString(2, barang.getKategoriBarang().name());
            stmt.setBigDecimal(3, BigDecimal.valueOf(barang.getStok()));
            stmt.setInt(4, barang.getHargaSatuan());
            stmt.setInt(5, barang.getIdBarang());
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteBarang(int idBarang) throws SQLException {
        String sql = "DELETE FROM barang WHERE idBarang = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idBarang);
            return stmt.executeUpdate() > 0;
        }
    }
}
