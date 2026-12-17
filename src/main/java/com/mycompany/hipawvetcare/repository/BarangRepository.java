/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.config.IConnectionProvider;
import com.mycompany.hipawvetcare.model.Barang;
import com.mycompany.hipawvetcare.model.KategoriBarang;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
/**
 *
 * @author syahrilfarhan
 */
public class BarangRepository implements IBarangRepository {
    private static final int BATAS_HASIL = 50;
    private static final char KARAKTER_ESCAPE = '!';

    private static final String SELECT_BARANG
            = "SELECT idBarang, namaBarang, kategoriBarang, stok, hargaSatuan FROM barang ";

    private final IConnectionProvider db;

    public BarangRepository(IConnectionProvider db) {
        this.db = db;
    }

    @Override
    public List<Barang> getDaftarObat(String kata) throws SQLException {
        String sql = SELECT_BARANG + "WHERE kategoriBarang = ? AND namaBarang LIKE ? ESCAPE '"
                + KARAKTER_ESCAPE + "' ORDER BY namaBarang LIMIT " + BATAS_HASIL;
        List<Barang> daftar = new ArrayList<>();
        try (Connection conn = db.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, KategoriBarang.OBAT.name());
            stmt.setString(2, "%" + escapeLike(kata) + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    daftar.add(mapBarang(rs));
                }
            }
        }
        return daftar;
    }

    @Override
    public Optional<Barang> findObatById(int idBarang) throws SQLException {
        String sql = SELECT_BARANG + "WHERE idBarang = ? AND kategoriBarang = ?";
        try (Connection conn = db.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idBarang);
            stmt.setString(2, KategoriBarang.OBAT.name());
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? Optional.of(mapBarang(rs)) : Optional.empty();
            }
        }
    }

    /** Karakter % dan _ yang diketik pengguna dianggap huruf biasa, bukan pola. */
    private String escapeLike(String kata) {
        String bersih = kata == null ? "" : kata.trim();
        return bersih.replace("" + KARAKTER_ESCAPE, "" + KARAKTER_ESCAPE + KARAKTER_ESCAPE)
                .replace("%", KARAKTER_ESCAPE + "%")
                .replace("_", KARAKTER_ESCAPE + "_");
    }

    private Barang mapBarang(ResultSet rs) throws SQLException {
        return new Barang(
                rs.getInt("idBarang"),
                rs.getString("namaBarang"),
                KategoriBarang.valueOf(rs.getString("kategoriBarang")),
                rs.getBigDecimal("stok").doubleValue(),
                rs.getInt("hargaSatuan")
        );
    }
}
