    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.controller.AuthController;
import com.mycompany.hipawvetcare.controller.PemeriksaanController;
import com.mycompany.hipawvetcare.model.User;

import javax.swing.JFrame;

/**
 *
 * @author syahrilfarhan
 */
public class DokterDashboardFactory {

    private DokterDashboardFactory() {
    }

    public static JFrame createDashboard(
            User petugas,
            AuthController authController,
            PemeriksaanController pemeriksaanController,
            DashboardFactory dashboardFactory) {

        return new DokterFrame(
                authController,
                pemeriksaanController,
                dashboardFactory,
                petugas
        );
    }
}