package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.Percakapan;
import com.mycompany.hipawvetcare.model.Pesan;
import com.mycompany.hipawvetcare.model.User;
import com.mycompany.hipawvetcare.repository.IAdminPesanRepository;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author LEGION
 */
public class AdminPesanService implements IAdminPesanService {

    private final IAdminPesanRepository adminPesanRepository;

    public AdminPesanService(IAdminPesanRepository adminPesanRepository) {
        this.adminPesanRepository = adminPesanRepository;
    }

    @Override
    public List<User> getDaftarPelanggan() throws SQLException {
        return adminPesanRepository.getDaftarPelanggan();
    }

    @Override
    public List<Percakapan> getAllPercakapan() throws SQLException {
        return adminPesanRepository.getAllPercakapan();
    }

    @Override
    public boolean createPercakapan(int idPelanggan) throws SQLException {
        if (idPelanggan <= 0) {
            return false;
        }
        return adminPesanRepository.createPercakapan(idPelanggan, LocalDateTime.now());
    }

    @Override
    public List<Pesan> getPesanByPercakapan(int idPercakapan) throws SQLException {
        if (idPercakapan <= 0) {
            return new ArrayList<>();
        }
        return adminPesanRepository.getPesanByPercakapan(idPercakapan);
    }

    @Override
    public boolean kirimBalasan(Percakapan percakapan, User staff, String isiPesan) throws SQLException {
        if (percakapan == null || staff == null || isiPesan == null || isiPesan.isBlank()) {
            return false;
        }
        if ("TUTUP".equals(percakapan.getStatusPercakapan())) {
            return false;
        }
        Pesan pesan = new Pesan(
                0,
                percakapan.getIdPercakapan(),
                staff.getIdUser(),
                staff.getName(),
                "ADMINISTRATION",
                isiPesan.trim(),
                LocalDateTime.now()
        );
        return adminPesanRepository.kirimPesan(pesan);
    }

    @Override
    public boolean tutupPercakapan(int idPercakapan) throws SQLException {
        if (idPercakapan <= 0) {
            return false;
        }
        return adminPesanRepository.tutupPercakapan(idPercakapan);
    }
}
