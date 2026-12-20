package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.Invoice;
import com.mycompany.hipawvetcare.model.StatusPembayaran;
import com.mycompany.hipawvetcare.repository.IInvoiceRepository;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author LEGION
 */
public class InvoiceService implements IInvoiceService {

    private final IInvoiceRepository invoiceRepository;

    public InvoiceService(IInvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    @Override
    public List<Invoice> getAllInvoice(StatusPembayaran statusFilter) throws SQLException {
        List<Invoice> semua = invoiceRepository.getAllInvoice();
        if (statusFilter == null) {
            return semua;
        }
        List<Invoice> hasil = new ArrayList<>();
        for (Invoice invoice : semua) {
            if (invoice.getStatusPembayaran() == statusFilter) {
                hasil.add(invoice);
            }
        }
        return hasil;
    }

    @Override
    public List<String> getRincianObat(int idReservasi) throws SQLException {
        if (idReservasi <= 0) {
            return new ArrayList<>();
        }
        return invoiceRepository.getRincianObat(idReservasi);
    }

    @Override
    public boolean ubahStatusPembayaran(Invoice invoice, StatusPembayaran statusBaru) throws SQLException {
        if (invoice == null || statusBaru == null) {
            return false;
        }
        return invoiceRepository.updateStatusPembayaran(invoice, statusBaru);
    }

    @Override
    public List<Invoice> getInvoiceByCustomerId(int idUser, StatusPembayaran statusFilter) throws SQLException {
        List<Invoice> semua = invoiceRepository.getInvoiceByCustomerId(idUser);

        if (statusFilter == null) {
            return semua;
        }

        List<Invoice> hasil = new ArrayList<>();

        for (Invoice invoice : semua) {
            if (invoice.getStatusPembayaran() == statusFilter) {
                hasil.add(invoice);
            }
        }

        return hasil;
    }
}
