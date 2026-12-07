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

import com.mycompany.hipawvetcare.repository.IHewanRepository;
import com.mycompany.hipawvetcare.repository.HewanRepository;
import com.mycompany.hipawvetcare.service.IHewanService;
import com.mycompany.hipawvetcare.service.HewanService;
import com.mycompany.hipawvetcare.controller.HewanController;

import javax.swing.SwingUtilities;
import com.mycompany.hipawvetcare.view.LoginFrame;

/**
 *
 * @author Ray Wishnu
 */
public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            IUserRepository userRepository = new UserRepository();
            IAuthService authService = new AuthService(userRepository);
            AuthController authController = new AuthController(authService);

            // Hewan
            IHewanRepository hewanRepository = new HewanRepository();
            IHewanService hewanService = new HewanService(hewanRepository);
            HewanController hewanController = new HewanController(hewanService);

            // Login Frame
            LoginFrame loginFrame = new LoginFrame(authController, hewanController);
            loginFrame.setLocationRelativeTo(null);
            loginFrame.setVisible(true);

        });
    }
}
