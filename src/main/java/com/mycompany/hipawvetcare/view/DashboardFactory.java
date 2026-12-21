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
import com.mycompany.hipawvetcare.controller.AdministrasiController;
import com.mycompany.hipawvetcare.service.IInvoiceService;

import javax.swing.JFrame;

/**
 *
 * @author Ray Wishnu
 */
public class DashboardFactory {

    private final HewanController hewanController;
    private final LayananController layananController;
    private final ReservasiController reservasiController;
    private final IInvoiceService invoiceService;
    private final PemeriksaanController pemeriksaanController;
    private final AdministrasiController administrasiController;

    public DashboardFactory(
            HewanController hewanController,
            LayananController layananController,
            ReservasiController reservasiController,
            IInvoiceService invoiceService,
            PemeriksaanController pemeriksaanController,
            AdministrasiController administrasiController) {

        this.hewanController = hewanController;
        this.layananController = layananController;
        this.reservasiController = reservasiController;
        this.invoiceService = invoiceService;
        this.pemeriksaanController = pemeriksaanController;
        this.administrasiController = administrasiController;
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
                        invoiceService,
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
                return AdministrasiDashboardFactory.createDashboard(
                        user,
                        authController,
                        administrasiController,
                        login
                );
            }
            case ADMIN -> {
                return new SuperAdminFrame(authController, user);
            }
            default ->
                throw new IllegalArgumentException(
                        "Unsupported role: " + user.getRole()
                );
        }
    }
}
