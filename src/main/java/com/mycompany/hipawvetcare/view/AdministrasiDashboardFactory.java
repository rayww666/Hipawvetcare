package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.controller.AdministrasiController;
import com.mycompany.hipawvetcare.controller.AuthController;
import com.mycompany.hipawvetcare.model.User;
import com.mycompany.hipawvetcare.repository.AdminBarangRepository;
import com.mycompany.hipawvetcare.repository.AdminPesanRepository;
import com.mycompany.hipawvetcare.repository.AdminReservasiRepository;
import com.mycompany.hipawvetcare.repository.IAdminBarangRepository;
import com.mycompany.hipawvetcare.repository.IAdminPesanRepository;
import com.mycompany.hipawvetcare.repository.IAdminReservasiRepository;
import com.mycompany.hipawvetcare.repository.IInvoiceRepository;
import com.mycompany.hipawvetcare.repository.InvoiceRepository;
import com.mycompany.hipawvetcare.service.AdminBarangService;
import com.mycompany.hipawvetcare.service.AdminPesanService;
import com.mycompany.hipawvetcare.service.AdminReservasiService;
import com.mycompany.hipawvetcare.service.IAdminBarangService;
import com.mycompany.hipawvetcare.service.IAdminPesanService;
import com.mycompany.hipawvetcare.service.IAdminReservasiService;
import com.mycompany.hipawvetcare.service.IInvoiceService;
import com.mycompany.hipawvetcare.service.InvoiceService;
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
            LoginFrame login) {

        IAdminReservasiRepository reservasiRepository = new AdminReservasiRepository();
        IAdminReservasiService reservasiService = new AdminReservasiService(reservasiRepository);

        IAdminBarangRepository barangRepository = new AdminBarangRepository();
        IAdminBarangService barangService = new AdminBarangService(barangRepository);

        IInvoiceRepository invoiceRepository = new InvoiceRepository();
        IInvoiceService invoiceService = new InvoiceService(invoiceRepository);

        IAdminPesanRepository pesanRepository = new AdminPesanRepository();
        IAdminPesanService pesanService = new AdminPesanService(pesanRepository);

        AdministrasiController administrasiController = new AdministrasiController(
                reservasiService,
                barangService,
                invoiceService,
                pesanService
        );

        return new AdministrasiFrame(authController, administrasiController, staff, login);
    }
}
