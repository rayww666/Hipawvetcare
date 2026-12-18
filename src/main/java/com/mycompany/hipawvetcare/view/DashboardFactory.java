/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.model.User;
import com.mycompany.hipawvetcare.controller.AuthController;
import com.mycompany.hipawvetcare.controller.HewanController;
import com.mycompany.hipawvetcare.controller.LayananController;
import com.mycompany.hipawvetcare.controller.PemeriksaanController;
import com.mycompany.hipawvetcare.controller.ReservasiController;

import javax.swing.JFrame;

/**
 *
 * @author Ray Wishnu
 */
public class DashboardFactory {

    private final HewanController hewanController;
    private final LayananController layananController;
    private final ReservasiController reservasiController;
    private final PemeriksaanController pemeriksaanController;

    public DashboardFactory(
            HewanController hewanController,
            LayananController layananController,
            ReservasiController reservasiController,
            PemeriksaanController pemeriksaanController) {

        this.hewanController = hewanController;
        this.layananController = layananController;
        this.reservasiController = reservasiController;
        this.pemeriksaanController = pemeriksaanController;
    }

    public JFrame createDashboard(
            User user,
            AuthController authController,
            LoginFrame login) {

        switch (user.getRole()) {

            case CUSTOMER -> {
                return new CustomerFrame(
                        hewanController,
                        layananController,
                        reservasiController,
                        user,
                        login
                );
            }

            case DOKTER, PARAMEDIC -> {
                return DokterDashboardFactory.createDashboard(
                        user,
                        authController,
                        pemeriksaanController,
                        this
                );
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
