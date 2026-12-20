package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.controller.AdministrasiController;
import com.mycompany.hipawvetcare.controller.AuthController;
import com.mycompany.hipawvetcare.model.User;
import javax.swing.JFrame;

/**
 *
 * @author LEGION
 */
public class AdministrasiDashboardFactory {

    private AdministrasiDashboardFactory() {
    }

    public static JFrame createDashboard(
            User staff,
            AuthController authController,
            AdministrasiController administrasiController,
            LoginFrame login) {

        return new AdministrasiFrame(
                authController,
                administrasiController,
                staff,
                login
        );
    }
}
