/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.controller;

import com.mycompany.hipawvetcare.service.IAuthService;
import com.mycompany.hipawvetcare.model.User;

import java.sql.SQLException;

/**
 *
 * @author Ray Wishnu
 */
public class AuthController {

    private final IAuthService authService;

    public AuthController(IAuthService authService) {
        this.authService = authService;
    }

    public boolean register(String name, String username, String email, String password) throws SQLException {
        return authService.register(
                name,
                username,
                email,
                password
        );
    }

    public User login(String username, String password) throws SQLException {
        return authService.login(username, password);
    }
}
