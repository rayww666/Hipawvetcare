/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare;

import com.mycompany.hipawvetcare.repository.*;
import com.mycompany.hipawvetcare.service.*;
import com.mycompany.hipawvetcare.controller.*;

import com.mycompany.hipawvetcare.config.DefaultConnectionProvider;
import com.mycompany.hipawvetcare.config.IConnectionProvider;

import com.mycompany.hipawvetcare.view.DashboardFactory;
import com.mycompany.hipawvetcare.view.LoginFrame;

import java.time.Clock;
import javax.swing.SwingUtilities;

/**
 *
 * @author Ray Wishnu
 */
public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // =====================================
            // DATABASE CONNECTION
            // =====================================
            IConnectionProvider connectionProvider
                    = new DefaultConnectionProvider();

            // =====================================
            // REPOSITORIES
            // =====================================
            // Authentication & Customer
            IUserRepository userRepository
                    = new UserRepository(connectionProvider);

            IHewanRepository hewanRepository
                    = new HewanRepository(connectionProvider);

            ILayananRepository layananRepository
                    = new LayananRepository(connectionProvider);

            IReservasiRepository reservasiRepository
                    = new ReservasiRepository(connectionProvider);

            IInvoiceRepository invoiceRepository
                    = new InvoiceRepository(connectionProvider);

            // Administration
            IAdminReservasiRepository adminReservasiRepository
                    = new AdminReservasiRepository();

            IAdminBarangRepository adminBarangRepository
                    = new AdminBarangRepository();

            IAdminPesanRepository adminPesanRepository
                    = new AdminPesanRepository();

            // Medical Examination
            IAntreanRepository antreanRepository
                    = new AntreanRepository(connectionProvider);

            RekamMedisRepository rekamMedisRepository
                    = new RekamMedisRepository(connectionProvider);

            IBarangRepository barangRepository
                    = new BarangRepository(connectionProvider);

            IResepRepository resepRepository
                    = new ResepRepository(connectionProvider);

            IPenyelesaianRepository penyelesaianRepository
                    = new PenyelesaianRepository(connectionProvider);

            // =====================================
            // SERVICES
            // =====================================
            // Authentication & Customer
            IAuthService authService
                    = new AuthService(userRepository);

            IHewanService hewanService
                    = new HewanService(hewanRepository);

            ILayananService layananService
                    = new LayananService(layananRepository);

            IReservasiService reservasiService
                    = new ReservasiService(reservasiRepository);

            IInvoiceService invoiceService
                    = new InvoiceService(invoiceRepository);

            // Administration
            IAdminReservasiService adminReservasiService
                    = new AdminReservasiService(adminReservasiRepository);

            IAdminBarangService adminBarangService
                    = new AdminBarangService(adminBarangRepository);

            IAdminPesanService adminPesanService
                    = new AdminPesanService(adminPesanRepository);

            // Medical Examination
            IIntegrationClient integrationClient
                    = new IntegrationClient(
                            antreanRepository,
                            barangRepository
                    );

            Clock clock = Clock.systemDefaultZone();

            IAgendaAntreanService agendaAntreanService
                    = new AgendaAntreanService(
                            integrationClient,
                            rekamMedisRepository,
                            clock
                    );

            IRiwayatMedisService riwayatMedisService
                    = new RiwayatMedisService(rekamMedisRepository);

            IRekamMedisService rekamMedisService
                    = new RekamMedisService(
                            rekamMedisRepository,
                            penyelesaianRepository,
                            clock
                    );

            IResepService resepService
                    = new ResepService(
                            resepRepository,
                            rekamMedisRepository,
                            integrationClient
                    );

            // =====================================
            // CONTROLLERS
            // =====================================
            AuthController authController
                    = new AuthController(authService);

            HewanController hewanController
                    = new HewanController(hewanService);

            LayananController layananController
                    = new LayananController(layananService);

            ReservasiController reservasiController
                    = new ReservasiController(reservasiService);

            PemeriksaanController pemeriksaanController
                    = new PemeriksaanController(
                            integrationClient,
                            agendaAntreanService,
                            riwayatMedisService,
                            rekamMedisService,
                            resepService
                    );

            AdministrasiController administrasiController
                    = new AdministrasiController(
                            adminReservasiService,
                            adminBarangService,
                            invoiceService,
                            adminPesanService
                    );

            // =====================================
            // DASHBOARD FACTORY
            // =====================================
            DashboardFactory dashboardFactory
                    = new DashboardFactory(
                            hewanController,
                            layananController,
                            reservasiController,
                            invoiceService,
                            pemeriksaanController,
                            administrasiController
                    );

            // =====================================
            // LOGIN FRAME
            // =====================================
            LoginFrame loginFrame
                    = new LoginFrame(
                            authController,
                            dashboardFactory
                    );

            loginFrame.setLocationRelativeTo(null);
            loginFrame.setVisible(true);

        });
    }
}
