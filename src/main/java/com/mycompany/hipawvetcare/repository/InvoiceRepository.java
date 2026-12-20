package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.config.IConnectionProvider;
import com.mycompany.hipawvetcare.model.Invoice;
import com.mycompany.hipawvetcare.model.StatusPembayaran;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author LEGION
 */
public class InvoiceRepository implements IInvoiceRepository {

    private final IConnectionProvider connectionProvider;

    public InvoiceRepository(IConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    private void ensureTableExists(Connection conn) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS invoice ("
                + "idInvoice INT AUTO_INCREMENT PRIMARY KEY, "
                + "idReservasi INT NOT NULL UNIQUE, "
                + "idRekamMedis INT NULL, "
                + "tanggalInvoice DATE NOT NULL, "
                + "subtotalLayanan INT NOT NULL DEFAULT 0, "
                + "subtotalObat INT NOT NULL DEFAULT 0, "
                + "totalTagihan INT NOT NULL DEFAULT 0, "
                + "statusPembayaran VARCHAR(30) NOT NULL DEFAULT 'BELUM_LUNAS'"
                + ")";
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    @Override
    public List<Invoice> getAllInvoice() throws SQLException {
        String sql = "SELECT COALESCE(inv.idInvoice, 0) AS idInvoice, r.idReservasi, "
                + "COALESCE(rm.idRekamMedis, 0) AS idRekamMedis, "
                + "u.nama AS namaPelanggan, h.nama AS namaHewan, l.namaLayanan, "
                + "COALESCE(inv.tanggalInvoice, r.tanggalReservasi) AS tanggalInvoice, "
                + "l.harga AS hargaLayanan, "
                + "COALESCE(SUM(ir.jumlah * b.hargaSatuan), 0) AS hitungObat, "
                + "inv.subtotalLayanan, inv.subtotalObat, inv.totalTagihan, "
                + "COALESCE(inv.statusPembayaran, 'BELUM_LUNAS') AS statusPembayaran, "
                + "COALESCE(rm.diagnosis, '-') AS diagnosis "
                + "FROM reservasi r "
                + "JOIN users u ON u.idUser = r.idUser "
                + "JOIN animals h ON h.idHewan = r.idHewan "
                + "JOIN layanan l ON l.idLayanan = r.idLayanan "
                + "LEFT JOIN rekam_medis rm ON rm.idReservasi = r.idReservasi "
                + "LEFT JOIN resep rs ON rs.idRekamMedis = rm.idRekamMedis "
                + "LEFT JOIN item_resep ir ON ir.idResep = rs.idResep "
                + "LEFT JOIN barang b ON b.idBarang = ir.idBarang "
                + "LEFT JOIN invoice inv ON inv.idReservasi = r.idReservasi "
                + "WHERE (r.statusReservasi = 'SELESAI' OR rm.statusRekam = 'TERKUNCI' OR inv.idInvoice IS NOT NULL) "
                + "GROUP BY r.idReservasi, inv.idInvoice, rm.idRekamMedis, u.nama, h.nama, "
                + "l.namaLayanan, inv.tanggalInvoice, r.tanggalReservasi, l.harga, "
                + "inv.subtotalLayanan, inv.subtotalObat, inv.totalTagihan, "
                + "inv.statusPembayaran, rm.diagnosis "
                + "ORDER BY tanggalInvoice DESC, r.idReservasi DESC";

        List<Invoice> daftar = new ArrayList<>();
        try (Connection conn = connectionProvider.getConnection()) {
            ensureTableExists(conn);
            try (PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int idInvoice = rs.getInt("idInvoice");
                    int subtotalLayanan;
                    int subtotalObat;
                    int totalTagihan;
                    if (idInvoice > 0) {
                        subtotalLayanan = rs.getInt("subtotalLayanan");
                        subtotalObat = rs.getInt("subtotalObat");
                        totalTagihan = rs.getInt("totalTagihan");
                    } else {
                        BigDecimal hargaLayanan = rs.getBigDecimal("hargaLayanan");
                        BigDecimal hitungObat = rs.getBigDecimal("hitungObat");
                        subtotalLayanan = hargaLayanan == null ? 0 : hargaLayanan.intValue();
                        subtotalObat = hitungObat == null ? 0 : (int) Math.round(hitungObat.doubleValue());
                        totalTagihan = subtotalLayanan + subtotalObat;
                    }
                    Date tgl = rs.getDate("tanggalInvoice");
                    LocalDate tanggalInvoice = tgl == null ? LocalDate.now() : tgl.toLocalDate();
                    daftar.add(new Invoice(
                            idInvoice,
                            rs.getInt("idReservasi"),
                            rs.getInt("idRekamMedis"),
                            rs.getString("namaPelanggan"),
                            rs.getString("namaHewan"),
                            rs.getString("namaLayanan"),
                            tanggalInvoice,
                            subtotalLayanan,
                            subtotalObat,
                            totalTagihan,
                            StatusPembayaran.valueOf(rs.getString("statusPembayaran")),
                            rs.getString("diagnosis")
                    ));
                }
            }
        }
        return daftar;
    }

    @Override
    public List<String> getRincianObat(int idReservasi) throws SQLException {
        String sql = "SELECT b.namaBarang, ir.jumlah, b.hargaSatuan, ir.dosisAturanPakai "
                + "FROM rekam_medis rm "
                + "JOIN resep rs ON rs.idRekamMedis = rm.idRekamMedis "
                + "JOIN item_resep ir ON ir.idResep = rs.idResep "
                + "JOIN barang b ON b.idBarang = ir.idBarang "
                + "WHERE rm.idReservasi = ? "
                + "ORDER BY ir.idItemResep ASC";
        List<String> rincian = new ArrayList<>();
        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idReservasi);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String nama = rs.getString("namaBarang");
                    double jumlah = rs.getBigDecimal("jumlah").doubleValue();
                    int harga = rs.getInt("hargaSatuan");
                    int subtotal = (int) Math.round(jumlah * harga);
                    String dosis = rs.getString("dosisAturanPakai");
                    rincian.add(nama + " x" + BigDecimal.valueOf(jumlah).stripTrailingZeros().toPlainString()
                            + " (Rp " + harga + ") = Rp " + subtotal + " | " + dosis);
                }
            }
        }
        return rincian;
    }

    @Override
    public boolean updateStatusPembayaran(Invoice invoice, StatusPembayaran statusBaru) throws SQLException {
        String sql = "INSERT INTO invoice (idReservasi, idRekamMedis, tanggalInvoice, "
                + "subtotalLayanan, subtotalObat, totalTagihan, statusPembayaran) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE "
                + "idRekamMedis = VALUES(idRekamMedis), "
                + "subtotalLayanan = VALUES(subtotalLayanan), "
                + "subtotalObat = VALUES(subtotalObat), "
                + "totalTagihan = VALUES(totalTagihan), "
                + "statusPembayaran = VALUES(statusPembayaran)";
        try (Connection conn = connectionProvider.getConnection()) {
            ensureTableExists(conn);
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, invoice.getIdReservasi());
                if (invoice.getIdRekamMedis() > 0) {
                    stmt.setInt(2, invoice.getIdRekamMedis());
                } else {
                    stmt.setNull(2, Types.INTEGER);
                }
                stmt.setDate(3, Date.valueOf(invoice.getTanggalInvoice()));
                stmt.setInt(4, invoice.getSubtotalLayanan());
                stmt.setInt(5, invoice.getSubtotalObat());
                stmt.setInt(6, invoice.getTotalTagihan());
                stmt.setString(7, statusBaru.name());
                return stmt.executeUpdate() > 0;
            }
        }
    }

    @Override
    public List<Invoice> getInvoiceByCustomerId(int idUser) throws SQLException {
        String sql = "SELECT COALESCE(inv.idInvoice, 0) AS idInvoice, r.idReservasi, "
                + "COALESCE(rm.idRekamMedis, 0) AS idRekamMedis, "
                + "u.nama AS namaPelanggan, h.nama AS namaHewan, l.namaLayanan, "
                + "COALESCE(inv.tanggalInvoice, r.tanggalReservasi) AS tanggalInvoice, "
                + "l.harga AS hargaLayanan, "
                + "COALESCE(SUM(ir.jumlah * b.hargaSatuan), 0) AS hitungObat, "
                + "inv.subtotalLayanan, inv.subtotalObat, inv.totalTagihan, "
                + "COALESCE(inv.statusPembayaran, 'BELUM_LUNAS') AS statusPembayaran, "
                + "COALESCE(rm.diagnosis, '-') AS diagnosis "
                + "FROM reservasi r "
                + "JOIN users u ON u.idUser = r.idUser "
                + "JOIN animals h ON h.idHewan = r.idHewan "
                + "JOIN layanan l ON l.idLayanan = r.idLayanan "
                + "LEFT JOIN rekam_medis rm ON rm.idReservasi = r.idReservasi "
                + "LEFT JOIN resep rs ON rs.idRekamMedis = rm.idRekamMedis "
                + "LEFT JOIN item_resep ir ON ir.idResep = rs.idResep "
                + "LEFT JOIN barang b ON b.idBarang = ir.idBarang "
                + "JOIN invoice inv ON inv.idReservasi = r.idReservasi "
                + "WHERE r.idUser = ? "
                + "GROUP BY r.idReservasi, inv.idInvoice, rm.idRekamMedis, u.nama, h.nama, "
                + "l.namaLayanan, inv.tanggalInvoice, r.tanggalReservasi, l.harga, "
                + "inv.subtotalLayanan, inv.subtotalObat, inv.totalTagihan, "
                + "inv.statusPembayaran, rm.diagnosis "
                + "ORDER BY tanggalInvoice DESC, r.idReservasi DESC";

        List<Invoice> daftar = new ArrayList<>();

        try (Connection conn = connectionProvider.getConnection()) {
            ensureTableExists(conn);

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, idUser);

                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        Date tgl = rs.getDate("tanggalInvoice");
                        LocalDate tanggalInvoice = tgl == null
                                ? LocalDate.now()
                                : tgl.toLocalDate();

                        daftar.add(new Invoice(
                                rs.getInt("idInvoice"),
                                rs.getInt("idReservasi"),
                                rs.getInt("idRekamMedis"),
                                rs.getString("namaPelanggan"),
                                rs.getString("namaHewan"),
                                rs.getString("namaLayanan"),
                                tanggalInvoice,
                                rs.getInt("subtotalLayanan"),
                                rs.getInt("subtotalObat"),
                                rs.getInt("totalTagihan"),
                                StatusPembayaran.valueOf(
                                        rs.getString("statusPembayaran")
                                ),
                                rs.getString("diagnosis")
                        ));
                    }
                }
            }
        }

        return daftar;
    }
}
