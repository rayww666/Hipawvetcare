/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare;

import com.mycompany.hipawvetcare.repository.IUserRepository;
import com.mycompany.hipawvetcare.repository.UserRepository;

import com.mycompany.hipawvetcare.service.IAuthService;
import com.mycompany.hipawvetcare.service.AuthService;
import com.mycompany.hipawvetcare.controller.AuthController;

import javax.swing.SwingUtilities;
import com.mycompany.hipawvetcare.view.LoginFrame;

/**
 *
 * @author Ray Wishnu
 */
public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            
            // Authentication dependencies
            IUserRepository userRepository = new UserRepository();
            IAuthService authService = new AuthService(userRepository);
            AuthController authController = new AuthController(authService);

            // Login Frame
            LoginFrame loginFrame = new LoginFrame(authController);
            loginFrame.setVisible(true);

        });
    }
}
