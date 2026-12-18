package com.mycompany.hipawvetcare.controller;

import com.mycompany.hipawvetcare.model.Barang;
import com.mycompany.hipawvetcare.model.Invoice;
import com.mycompany.hipawvetcare.model.KategoriBarang;
import com.mycompany.hipawvetcare.model.Percakapan;
import com.mycompany.hipawvetcare.model.Pesan;
import com.mycompany.hipawvetcare.model.ReservasiAdminView;
import com.mycompany.hipawvetcare.model.Role;
import com.mycompany.hipawvetcare.model.StatusPembayaran;
import com.mycompany.hipawvetcare.model.StatusReservasi;
import com.mycompany.hipawvetcare.model.User;
import com.mycompany.hipawvetcare.service.IAdminBarangService;
import com.mycompany.hipawvetcare.service.IAdminPesanService;
import com.mycompany.hipawvetcare.service.IAdminReservasiService;
import com.mycompany.hipawvetcare.service.IInvoiceService;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 *
 * @author LEGION
 */
public class AdministrasiController {

    private final IAdminReservasiService reservasiService;
    private final IAdminBarangService barangService;
    private final IInvoiceService invoiceService;
    private final IAdminPesanService pesanService;

    public AdministrasiController(
            IAdminReservasiService reservasiService,
            IAdminBarangService barangService,
            IInvoiceService invoiceService,
            IAdminPesanService pesanService) {
        this.reservasiService = reservasiService;
        this.barangService = barangService;
        this.invoiceService = invoiceService;
        this.pesanService = pesanService;
    }

    public List<ReservasiAdminView> getReservasi(User staff, LocalDate tanggal, StatusReservasi status, String keyword) throws SQLException {
        pastikanStafAdministrasi(staff);
        return reservasiService.getReservasi(tanggal, status, keyword);
    }

    public boolean checkInPasien(User staff, ReservasiAdminView reservasi) throws SQLException {
        pastikanStafAdministrasi(staff);
        return reservasiService.checkInPasien(reservasi);
    }

    public boolean updateStatusReservasi(User staff, int idReservasi, StatusReservasi statusBaru) throws SQLException {
        pastikanStafAdministrasi(staff);
        return reservasiService.updateStatusReservasi(idReservasi, statusBaru);
    }

    public boolean rescheduleReservasi(User staff, int idReservasi, LocalDate tanggalBaru, LocalTime jamBaru) throws SQLException {
        pastikanStafAdministrasi(staff);
        return reservasiService.rescheduleReservasi(idReservasi, tanggalBaru, jamBaru);
    }

    public List<Barang> getAllBarang(User staff, String keyword) throws SQLException {
        pastikanStafAdministrasi(staff);
        return barangService.getAllBarang(keyword);
    }

    public boolean addBarang(User staff, String namaBarang, KategoriBarang kategoriBarang, double stok, int hargaSatuan) throws SQLException {
        pastikanStafAdministrasi(staff);
        return barangService.addBarang(namaBarang, kategoriBarang, stok, hargaSatuan);
    }

    public boolean updateBarang(User staff, int idBarang, String namaBarang, KategoriBarang kategoriBarang, double stok, int hargaSatuan) throws SQLException {
        pastikanStafAdministrasi(staff);
        return barangService.updateBarang(idBarang, namaBarang, kategoriBarang, stok, hargaSatuan);
    }

    public boolean deleteBarang(User staff, int idBarang) throws SQLException {
        pastikanStafAdministrasi(staff);
        return barangService.deleteBarang(idBarang);
    }

    public List<Invoice> getAllInvoice(User staff, StatusPembayaran statusFilter) throws SQLException {
        pastikanStafAdministrasi(staff);
        return invoiceService.getAllInvoice(statusFilter);
    }

    public List<String> getRincianObat(User staff, int idReservasi) throws SQLException {
        pastikanStafAdministrasi(staff);
        return invoiceService.getRincianObat(idReservasi);
    }

    public boolean ubahStatusPembayaran(User staff, Invoice invoice, StatusPembayaran statusBaru) throws SQLException {
        pastikanStafAdministrasi(staff);
        return invoiceService.ubahStatusPembayaran(invoice, statusBaru);
    }

    public List<User> getDaftarPelanggan(User staff) throws SQLException {
        pastikanStafAdministrasi(staff);
        return pesanService.getDaftarPelanggan();
    }

    public List<Percakapan> getAllPercakapan(User staff) throws SQLException {
        pastikanStafAdministrasi(staff);
        return pesanService.getAllPercakapan();
    }

    public boolean createPercakapan(User staff, int idPelanggan) throws SQLException {
        pastikanStafAdministrasi(staff);
        return pesanService.createPercakapan(idPelanggan);
    }

    public List<Pesan> getPesanByPercakapan(User staff, int idPercakapan) throws SQLException {
        pastikanStafAdministrasi(staff);
        return pesanService.getPesanByPercakapan(idPercakapan);
    }

    public boolean kirimBalasan(User staff, Percakapan percakapan, String isiPesan) throws SQLException {
        pastikanStafAdministrasi(staff);
        return pesanService.kirimBalasan(percakapan, staff, isiPesan);
    }

    public boolean tutupPercakapan(User staff, int idPercakapan) throws SQLException {
        pastikanStafAdministrasi(staff);
        return pesanService.tutupPercakapan(idPercakapan);
    }

    private void pastikanStafAdministrasi(User staff) {
        if (staff == null || staff.getRole() != Role.ADMINISTRATION) {
            throw new SecurityException("Akses ditolak");
        }
    }
}
