/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.config.IConnectionProvider;
import com.mycompany.hipawvetcare.model.ItemResep;
import com.mycompany.hipawvetcare.model.Resep;
import com.mycompany.hipawvetcare.model.TipeItemResep;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */
public class ResepRepository implements IResepRepository {

    /** Kode error MySQL untuk pelanggaran kunci UNIQUE. */
    private static final int KODE_DUPLIKAT = 1062;

    private final IConnectionProvider db;

    public ResepRepository(IConnectionProvider db) {
        this.db = db;
    }

    @Override
    public Optional<Resep> findByIdRekamMedis(int idRekamMedis) throws SQLException {
        try (Connection conn = db.getConnection()) {
            Optional<Resep> resep = cariResep(conn, idRekamMedis);
            if (resep.isPresent()) {
                isiItem(conn, resep.get());
            }
            return resep;
        }
    }

    @Override
    public boolean buatResep(int idRekamMedis) throws SQLException {
        String sql = "INSERT INTO resep (idRekamMedis) VALUES (?)";
        try (Connection conn = db.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idRekamMedis);
            return stmt.executeUpdate() > 0;
        } catch (SQLIntegrityConstraintViolationException e) {
            if (e.getErrorCode() == KODE_DUPLIKAT) {
                return false;
            }
            throw e;
        }
    }

    @Override
    public boolean tambahItem(ItemResep item) throws SQLException {
        String sql = "INSERT INTO item_resep (idResep, tipe, idBarang, jumlah, dosisAturanPakai) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = db.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, item.getIdResep());
            stmt.setString(2, item.getTipe().name());
            stmt.setInt(3, item.getIdBarang());
            stmt.setBigDecimal(4, BigDecimal.valueOf(item.getJumlah()));
            stmt.setString(5, item.getDosisAturanPakai());
            return stmt.executeUpdate() > 0;
        }
    }

    private Optional<Resep> cariResep(Connection conn, int idRekamMedis) throws SQLException {
        String sql = "SELECT idResep, idRekamMedis FROM resep WHERE idRekamMedis = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idRekamMedis);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next()
                        ? Optional.of(new Resep(rs.getInt("idResep"), rs.getInt("idRekamMedis")))
                        : Optional.empty();
            }
        }
    }

    private void isiItem(Connection conn, Resep resep) throws SQLException {
        String sql = "SELECT ir.idItemResep, ir.idResep, ir.tipe, ir.idBarang, b.namaBarang, "
                + "ir.jumlah, ir.dosisAturanPakai "
                + "FROM item_resep ir JOIN barang b ON b.idBarang = ir.idBarang "
                + "WHERE ir.idResep = ? ORDER BY ir.idItemResep";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, resep.getIdResep());
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    resep.tambahItem(mapItemResep(rs));
                }
            }
        }
    }

    private ItemResep mapItemResep(ResultSet rs) throws SQLException {
        return new ItemResep(
                rs.getInt("idItemResep"),
                rs.getInt("idResep"),
                TipeItemResep.valueOf(rs.getString("tipe")),
                rs.getInt("idBarang"),
                rs.getString("namaBarang"),
                rs.getBigDecimal("jumlah").doubleValue(),
                rs.getString("dosisAturanPakai")
        );
    }
}
