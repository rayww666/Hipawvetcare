package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.config.DatabaseConnection;
import com.mycompany.hipawvetcare.model.Percakapan;
import com.mycompany.hipawvetcare.model.Pesan;
import com.mycompany.hipawvetcare.model.Role;
import com.mycompany.hipawvetcare.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author LEGION
 */
public class AdminPesanRepository implements IAdminPesanRepository {

    private void ensureTablesExist(Connection conn) throws SQLException {
        String sqlPercakapan = "CREATE TABLE IF NOT EXISTS percakapan ("
                + "idPercakapan INT AUTO_INCREMENT PRIMARY KEY, "
                + "idPelanggan INT NOT NULL, "
                + "waktuDibuat DATETIME NOT NULL, "
                + "statusPercakapan VARCHAR(20) NOT NULL DEFAULT 'TERBUKA'"
                + ")";
        String sqlPesan = "CREATE TABLE IF NOT EXISTS pesan ("
                + "idPesan INT AUTO_INCREMENT PRIMARY KEY, "
                + "idPercakapan INT NOT NULL, "
                + "idPengirim INT NOT NULL, "
                + "tipePengirim VARCHAR(20) NOT NULL, "
                + "isiPesan TEXT NOT NULL, "
                + "waktuKirim DATETIME NOT NULL"
                + ")";
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sqlPercakapan);
            stmt.execute(sqlPesan);
        }
    }

    @Override
    public List<User> getDaftarPelanggan() throws SQLException {
        String sql = "SELECT idUser, nama, username, email, role "
                + "FROM users WHERE role = ? ORDER BY nama ASC";
        List<User> daftar = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, Role.CUSTOMER.name());
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new User(
                            rs.getInt("idUser"),
                            rs.getString("nama"),
                            rs.getString("username"),
                            rs.getString("email"),
                            "",
                            Role.valueOf(rs.getString("role"))
                    ));
                }
            }
        }
        return daftar;
    }

    @Override
    public List<Percakapan> getAllPercakapan() throws SQLException {
        String sql = "SELECT p.idPercakapan, p.idPelanggan, u.nama AS namaPelanggan, "
                + "p.waktuDibuat, p.statusPercakapan "
                + "FROM percakapan p "
                + "JOIN users u ON u.idUser = p.idPelanggan "
                + "ORDER BY p.waktuDibuat DESC, p.idPercakapan DESC";
        List<Percakapan> daftar = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection()) {
            ensureTablesExist(conn);
            try (PreparedStatement stmt = conn.prepareStatement(sql);
                    ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new Percakapan(
                            rs.getInt("idPercakapan"),
                            rs.getInt("idPelanggan"),
                            rs.getString("namaPelanggan"),
                            rs.getTimestamp("waktuDibuat").toLocalDateTime(),
                            rs.getString("statusPercakapan")
                    ));
                }
            }
        }
        return daftar;
    }

    @Override
    public boolean createPercakapan(int idPelanggan, LocalDateTime waktuDibuat) throws SQLException {
        String sql = "INSERT INTO percakapan (idPelanggan, waktuDibuat, statusPercakapan) "
                + "VALUES (?, ?, 'TERBUKA')";
        try (Connection conn = DatabaseConnection.getConnection()) {
            ensureTablesExist(conn);
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, idPelanggan);
                stmt.setTimestamp(2, Timestamp.valueOf(waktuDibuat));
                return stmt.executeUpdate() > 0;
            }
        }
    }

    @Override
    public List<Pesan> getPesanByPercakapan(int idPercakapan) throws SQLException {
        String sql = "SELECT ps.idPesan, ps.idPercakapan, ps.idPengirim, u.nama AS namaPengirim, "
                + "ps.tipePengirim, ps.isiPesan, ps.waktuKirim "
                + "FROM pesan ps "
                + "JOIN users u ON u.idUser = ps.idPengirim "
                + "WHERE ps.idPercakapan = ? "
                + "ORDER BY ps.waktuKirim ASC, ps.idPesan ASC";
        List<Pesan> daftar = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection()) {
            ensureTablesExist(conn);
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, idPercakapan);
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        daftar.add(new Pesan(
                                rs.getInt("idPesan"),
                                rs.getInt("idPercakapan"),
                                rs.getInt("idPengirim"),
                                rs.getString("namaPengirim"),
                                rs.getString("tipePengirim"),
                                rs.getString("isiPesan"),
                                rs.getTimestamp("waktuKirim").toLocalDateTime()
                        ));
                    }
                }
            }
        }
        return daftar;
    }

    @Override
    public boolean kirimPesan(Pesan pesan) throws SQLException {
        String sql = "INSERT INTO pesan (idPercakapan, idPengirim, tipePengirim, isiPesan, waktuKirim) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection()) {
            ensureTablesExist(conn);
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, pesan.getIdPercakapan());
                stmt.setInt(2, pesan.getIdPengirim());
                stmt.setString(3, pesan.getTipePengirim());
                stmt.setString(4, pesan.getIsiPesan());
                stmt.setTimestamp(5, Timestamp.valueOf(pesan.getWaktuKirim()));
                return stmt.executeUpdate() > 0;
            }
        }
    }

    @Override
    public boolean tutupPercakapan(int idPercakapan) throws SQLException {
        String sql = "UPDATE percakapan SET statusPercakapan = 'TUTUP' WHERE idPercakapan = ?";
        try (Connection conn = DatabaseConnection.getConnection()) {
            ensureTablesExist(conn);
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, idPercakapan);
                return stmt.executeUpdate() > 0;
            }
        }
    }
}
