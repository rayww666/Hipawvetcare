/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.model.User;
import com.mycompany.hipawvetcare.controller.AuthController;
import com.mycompany.hipawvetcare.controller.HewanController;
import com.mycompany.hipawvetcare.controller.LayananController;
import com.mycompany.hipawvetcare.controller.ReservasiController;

import com.mycompany.hipawvetcare.repository.IHewanRepository;
import com.mycompany.hipawvetcare.repository.HewanRepository;
import com.mycompany.hipawvetcare.service.IHewanService;
import com.mycompany.hipawvetcare.service.HewanService;

import com.mycompany.hipawvetcare.repository.ILayananRepository;
import com.mycompany.hipawvetcare.repository.LayananRepository;
import com.mycompany.hipawvetcare.service.ILayananService;
import com.mycompany.hipawvetcare.service.LayananService;

import com.mycompany.hipawvetcare.repository.IReservasiRepository;
import com.mycompany.hipawvetcare.repository.ReservasiRepository;
import com.mycompany.hipawvetcare.service.IReservasiService;
import com.mycompany.hipawvetcare.service.ReservasiService;

import javax.swing.JFrame;

/**
 *
 * @author Ray Wishnu
 */
public class DashboardFactory {

    public static JFrame createDashboard(
            User user,
            AuthController authController,
            LoginFrame login) {

        switch (user.getRole()) {

            case CUSTOMER -> {

                // Hewan dependencies
                IHewanRepository hewanRepository = new HewanRepository();
                IHewanService hewanService = new HewanService(hewanRepository);
                HewanController hewanController
                        = new HewanController(hewanService);

                // Layanan dependencies
                ILayananRepository layananRepository = new LayananRepository();
                ILayananService layananService
                        = new LayananService(layananRepository);
                LayananController layananController
                        = new LayananController(layananService);

                // Reservasi dependencies
                IReservasiRepository reservasiRepository = new ReservasiRepository();
                IReservasiService reservasiService
                        = new ReservasiService(reservasiRepository);
                ReservasiController reservasiController
                        = new ReservasiController(reservasiService);

                return new CustomerFrame(
                        hewanController,
                        layananController,
                        reservasiController,
                        user,
                        login
                );
            }
            
            case DOKTER, PARAMEDIC -> {
                return DokterDashboardFactory.createDashboard(user, authController);
            }

            case ADMINISTRATION -> {
                return AdministrasiDashboardFactory.createDashboard(user, authController, login);
            }

            default ->
                throw new IllegalArgumentException(
                        "Unsupported role: " + user.getRole()
                );
        }
    }
}
