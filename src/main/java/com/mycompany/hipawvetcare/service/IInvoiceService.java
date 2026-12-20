package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.Invoice;
import com.mycompany.hipawvetcare.model.StatusPembayaran;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author LEGION
 */
public interface IInvoiceService {

    List<Invoice> getAllInvoice(StatusPembayaran statusFilter) throws SQLException;

    List<String> getRincianObat(int idReservasi) throws SQLException;

    boolean ubahStatusPembayaran(Invoice invoice, StatusPembayaran statusBaru) throws SQLException;

    List<Invoice> getInvoiceByCustomerId(int idUser, StatusPembayaran statusFilter) throws SQLException;
}
