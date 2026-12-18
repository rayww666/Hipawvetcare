    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.config.DefaultConnectionProvider;
import com.mycompany.hipawvetcare.config.IConnectionProvider;
import com.mycompany.hipawvetcare.controller.AuthController;
import com.mycompany.hipawvetcare.controller.PemeriksaanController;
import com.mycompany.hipawvetcare.model.User;
import com.mycompany.hipawvetcare.repository.AntreanRepository;
import com.mycompany.hipawvetcare.repository.BarangRepository;
import com.mycompany.hipawvetcare.repository.IAntreanRepository;
import com.mycompany.hipawvetcare.repository.IBarangRepository;
import com.mycompany.hipawvetcare.repository.IPenyelesaianRepository;
import com.mycompany.hipawvetcare.repository.IResepRepository;
import com.mycompany.hipawvetcare.repository.PenyelesaianRepository;
import com.mycompany.hipawvetcare.repository.RekamMedisRepository;
import com.mycompany.hipawvetcare.repository.ResepRepository;
import com.mycompany.hipawvetcare.service.AgendaAntreanService;
import com.mycompany.hipawvetcare.service.IAgendaAntreanService;
import com.mycompany.hipawvetcare.service.IIntegrationClient;
import com.mycompany.hipawvetcare.service.IRekamMedisService;
import com.mycompany.hipawvetcare.service.IResepService;
import com.mycompany.hipawvetcare.service.IRiwayatMedisService;
import com.mycompany.hipawvetcare.service.IntegrationClient;
import com.mycompany.hipawvetcare.service.RekamMedisService;
import com.mycompany.hipawvetcare.service.ResepService;
import com.mycompany.hipawvetcare.service.RiwayatMedisService;
import java.time.Clock;
import javax.swing.JFrame;

/**
 *
 * @author syahrilfarhan
 */
public class DokterDashboardFactory {

    private DokterDashboardFactory() {
    }

    public static JFrame createDashboard(User petugas, AuthController authController) {
        IConnectionProvider db = new DefaultConnectionProvider();

        IAntreanRepository antreanRepository = new AntreanRepository(db);
        RekamMedisRepository rekamMedisRepository = new RekamMedisRepository(db);

        IBarangRepository barangRepository = new BarangRepository(db);
        IResepRepository resepRepository = new ResepRepository(db);
        IPenyelesaianRepository penyelesaianRepository = new PenyelesaianRepository(db);

        IIntegrationClient integrationClient
                = new IntegrationClient(antreanRepository, barangRepository);
        IAgendaAntreanService agendaAntreanService = new AgendaAntreanService(
                integrationClient, rekamMedisRepository, Clock.systemDefaultZone());

        IRiwayatMedisService riwayatMedisService = new RiwayatMedisService(rekamMedisRepository);
        IRekamMedisService rekamMedisService = new RekamMedisService(
                rekamMedisRepository, penyelesaianRepository, Clock.systemDefaultZone());
        IResepService resepService
                = new ResepService(resepRepository, rekamMedisRepository, integrationClient);

        PemeriksaanController pemeriksaanController = new PemeriksaanController(
                integrationClient, agendaAntreanService, riwayatMedisService,
                rekamMedisService, resepService);

        return new DokterFrame(authController, pemeriksaanController, petugas);
    }
}