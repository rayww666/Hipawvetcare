package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.Invoice;
import com.mycompany.hipawvetcare.model.StatusPembayaran;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author LEGION
 */
public interface IInvoiceRepository {

    List<Invoice> getAllInvoice() throws SQLException;

    List<String> getRincianObat(int idReservasi) throws SQLException;

    boolean updateStatusPembayaran(Invoice invoice, StatusPembayaran statusBaru) throws SQLException;
    
    List<Invoice> getInvoiceByCustomerId(int idUser) throws SQLException;
}
