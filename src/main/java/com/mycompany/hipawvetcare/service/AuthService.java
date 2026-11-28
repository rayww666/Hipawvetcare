/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.repository.IUserRepository;
import com.mycompany.hipawvetcare.model.User;
import java.sql.SQLException;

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
    public boolean register(User user) throws SQLException {

        if (userRepository.findByUsername(user.getUsername()) != null || userRepository.findByEmail(user.getEmail()) != null) {
            return false;
        }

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
}
