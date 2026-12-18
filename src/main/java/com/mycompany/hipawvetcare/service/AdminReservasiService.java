package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.ReservasiAdminView;
import com.mycompany.hipawvetcare.model.StatusReservasi;
import com.mycompany.hipawvetcare.repository.IAdminReservasiRepository;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 *
 * @author LEGION
 */
public class AdminReservasiService implements IAdminReservasiService {

    private final IAdminReservasiRepository adminReservasiRepository;

    public AdminReservasiService(IAdminReservasiRepository adminReservasiRepository) {
        this.adminReservasiRepository = adminReservasiRepository;
    }

    @Override
    public List<ReservasiAdminView> getReservasi(LocalDate tanggal, StatusReservasi status, String keyword) throws SQLException {
        return adminReservasiRepository.getReservasi(tanggal, status, keyword);
    }

    @Override
    public boolean checkInPasien(ReservasiAdminView reservasi) throws SQLException {
        if (reservasi == null || reservasi.getStatusReservasi() != StatusReservasi.MENUNGGU) {
            return false;
        }
        return adminReservasiRepository.updateStatusReservasi(
                reservasi.getIdReservasi(),
                StatusReservasi.DIKONFIRMASI
        );
    }

    @Override
    public boolean updateStatusReservasi(int idReservasi, StatusReservasi statusBaru) throws SQLException {
        if (idReservasi <= 0 || statusBaru == null) {
            return false;
        }
        return adminReservasiRepository.updateStatusReservasi(idReservasi, statusBaru);
    }

    @Override
    public boolean rescheduleReservasi(int idReservasi, LocalDate tanggalBaru, LocalTime jamBaru) throws SQLException {
        if (idReservasi <= 0 || tanggalBaru == null || jamBaru == null) {
            return false;
        }
        return adminReservasiRepository.rescheduleReservasi(idReservasi, tanggalBaru, jamBaru);
    }
}
