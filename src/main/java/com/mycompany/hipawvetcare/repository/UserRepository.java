/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.User;
import com.mycompany.hipawvetcare.model.Role;
import com.mycompany.hipawvetcare.config.IConnectionProvider;
import java.util.ArrayList;
import java.util.List;

import java.sql.*;

/**
 *
 * @author Ray Wishnu
 */
public class UserRepository implements IUserRepository {

    private final IConnectionProvider connectionProvider;

    public UserRepository(IConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    @Override
    public boolean registerUser(User user) throws SQLException {
        String sql = "INSERT INTO users (nama, username, email, password, role) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user.getName());
            stmt.setString(2, user.getUsername());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getPassword());
            stmt.setString(5, user.getRole().name());

            int rowInserted = stmt.executeUpdate();

            return rowInserted > 0;
        }
    }

    @Override
    public User findByUsername(String username) throws SQLException {
        String sql = "SELECT * FROM users WHERE username = ?";

        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);

            try (ResultSet rs = stmt.executeQuery();) {

                if (rs.next()) {
                    return new User(
                            rs.getInt("idUser"),
                            rs.getString("nama"),
                            rs.getString("username"),
                            rs.getString("email"),
                            rs.getString("password"),
                            Role.valueOf(rs.getString("role"))
                    );
                }
            }
        }

        return null;
    }

    @Override
    public User findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM users WHERE email = ?";

        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);

            try (ResultSet rs = stmt.executeQuery();) {

                if (rs.next()) {
                    return new User(
                            rs.getInt("idUser"),
                            rs.getString("nama"),
                            rs.getString("username"),
                            rs.getString("email"),
                            rs.getString("password"),
                            Role.valueOf(rs.getString("role"))
                    );
                }
            }
        }

        return null;
    }

    @Override
    public boolean resetPassword(int idUser, String password) throws SQLException {
        String sql = "UPDATE users "
                + "SET password = ? "
                + "WHERE idUser = ? ";

        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, password);
            stmt.setInt(2, idUser);

            int rowsUpdated = stmt.executeUpdate();

            return rowsUpdated > 0;
        }

    }

    @Override
    public List<User> findAll() throws SQLException {
        String sql = "SELECT idUser, nama, username, email, role "
                + "FROM users ORDER BY idUser";

        List<User> users = new ArrayList<>();

        try (Connection conn = connectionProvider.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                users.add(new User(
                        rs.getInt("idUser"),
                        rs.getString("nama"),
                        rs.getString("username"),
                        rs.getString("email"),
                        "", // Password tidak diambil untuk tampilan tabel
                        Role.valueOf(rs.getString("role"))
                ));
            }
        }

        return users;
    }
}
