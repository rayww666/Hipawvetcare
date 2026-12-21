/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.Role;
import com.mycompany.hipawvetcare.repository.IUserRepository;
import com.mycompany.hipawvetcare.model.User;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Ray Wishnu
 */
public class AuthService implements IAuthService {

    private final IUserRepository userRepository;

    public AuthService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public boolean register(String name, String username, String email, String password) throws SQLException {

        if (userRepository.findByUsername(username) != null || userRepository.findByEmail(email) != null) {
            return false;
        }

        User user = new User(
                0,
                name,
                username,
                email,
                password,
                Role.CUSTOMER
        );

        return userRepository.registerUser(user);
    }

    @Override
    public User login(String username, String password) throws SQLException {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            return null;
        }

        if (!user.getPassword().equals(password)) {
            return null;
        }

        return user;
    }

    @Override
    public User findByEmail(String email) throws SQLException {

        return userRepository.findByEmail(email);
    }

    @Override
    public boolean resetPassword(int idUser, String password) throws SQLException {

        return userRepository.resetPassword(idUser, password);

    }

    @Override
    public boolean createUserByAdmin(
            User currentUser,
            String name,
            String username,
            String email,
            String password,
            Role role
    ) throws SQLException {

        if (currentUser == null || currentUser.getRole() != Role.ADMIN) {
            throw new SecurityException("Hanya admin yang dapat membuat akun.");
        }

        name = name == null ? null : name.trim();
        username = username == null ? null : username.trim();
        email = email == null ? null : email.trim();

        if (name == null || name.isBlank()
                || username == null || username.isBlank()
                || email == null || email.isBlank()
                || password == null || password.isBlank()
                || role == null) {
            throw new IllegalArgumentException("Semua data akun wajib diisi.");
        }

        if (userRepository.findByUsername(username) != null
                || userRepository.findByEmail(email) != null) {
            return false;
        }

        User newUser = new User(
                0,
                name,
                username,
                email,
                password,
                role
        );

        return userRepository.registerUser(newUser);
    }

    @Override
    public List<User> findAllUsers() throws SQLException {
        return userRepository.findAll();
    }
}
