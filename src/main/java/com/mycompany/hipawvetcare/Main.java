/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare;

import com.mycompany.hipawvetcare.config.IConnectionProvider;
import com.mycompany.hipawvetcare.config.DefaultConnectionProvider;

import com.mycompany.hipawvetcare.repository.*;
import com.mycompany.hipawvetcare.service.*;
import com.mycompany.hipawvetcare.controller.*;

import java.time.Clock;

import com.mycompany.hipawvetcare.repository.IAntreanRepository;
import com.mycompany.hipawvetcare.repository.AntreanRepository;
import com.mycompany.hipawvetcare.repository.IBarangRepository;
import com.mycompany.hipawvetcare.repository.BarangRepository;
import com.mycompany.hipawvetcare.repository.IResepRepository;
import com.mycompany.hipawvetcare.repository.ResepRepository;
import com.mycompany.hipawvetcare.repository.IPenyelesaianRepository;
import com.mycompany.hipawvetcare.repository.PenyelesaianRepository;
import com.mycompany.hipawvetcare.repository.RekamMedisRepository;

import com.mycompany.hipawvetcare.service.IIntegrationClient;
import com.mycompany.hipawvetcare.service.IntegrationClient;
import com.mycompany.hipawvetcare.service.IAgendaAntreanService;
import com.mycompany.hipawvetcare.service.AgendaAntreanService;
import com.mycompany.hipawvetcare.service.IRiwayatMedisService;
import com.mycompany.hipawvetcare.service.RiwayatMedisService;
import com.mycompany.hipawvetcare.service.IRekamMedisService;
import com.mycompany.hipawvetcare.service.RekamMedisService;
import com.mycompany.hipawvetcare.service.IResepService;
import com.mycompany.hipawvetcare.service.ResepService;

import com.mycompany.hipawvetcare.controller.PemeriksaanController;
import com.mycompany.hipawvetcare.view.DashboardFactory;

import com.mycompany.hipawvetcare.view.LoginFrame;

import javax.swing.SwingUtilities;

/**
 *
 * @author Ray Wishnu
 */
public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Authentication dependencies
            IConnectionProvider connectionProvider
                    = new DefaultConnectionProvider();

            // Repositories
            IUserRepository userRepository
                    = new UserRepository(connectionProvider);

            IHewanRepository hewanRepository
                    = new HewanRepository(connectionProvider);

            ILayananRepository layananRepository
                    = new LayananRepository(connectionProvider);

            IReservasiRepository reservasiRepository
                    = new ReservasiRepository(connectionProvider);

            // Services
            IAuthService authService
                    = new AuthService(userRepository);

            IHewanService hewanService
                    = new HewanService(hewanRepository);

            ILayananService layananService
                    = new LayananService(layananRepository);

            IReservasiService reservasiService
                    = new ReservasiService(reservasiRepository);

            // Controllers
            AuthController authController
                    = new AuthController(authService);

            HewanController hewanController
                    = new HewanController(hewanService);

            LayananController layananController
                    = new LayananController(layananService);

            ReservasiController reservasiController
                    = new ReservasiController(reservasiService);

            // Examination repositories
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

            // Integration client
            IIntegrationClient integrationClient
                    = new IntegrationClient(antreanRepository, barangRepository);

            // Clock
            Clock clock = Clock.systemDefaultZone();

            // Examination services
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

            // Examination controller
            PemeriksaanController pemeriksaanController
                    = new PemeriksaanController(
                            integrationClient,
                            agendaAntreanService,
                            riwayatMedisService,
                            rekamMedisService,
                            resepService
                    );

            // Dashboard Factory
            DashboardFactory dashboardFactory
                    = new DashboardFactory(
                            hewanController,
                            layananController,
                            reservasiController,
                            pemeriksaanController
                    );

            LoginFrame loginFrame
                    = new LoginFrame(authController, dashboardFactory);

            loginFrame.setLocationRelativeTo(null);
            loginFrame.setVisible(true);

        });
    }
}
