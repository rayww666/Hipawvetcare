package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.Percakapan;
import com.mycompany.hipawvetcare.model.Pesan;
import com.mycompany.hipawvetcare.model.User;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author LEGION
 */
public interface IAdminPesanRepository {

    List<User> getDaftarPelanggan() throws SQLException;

    List<Percakapan> getAllPercakapan() throws SQLException;

    boolean createPercakapan(int idPelanggan, LocalDateTime waktuDibuat) throws SQLException;

    List<Pesan> getPesanByPercakapan(int idPercakapan) throws SQLException;

    boolean kirimPesan(Pesan pesan) throws SQLException;

    boolean tutupPercakapan(int idPercakapan) throws SQLException;
}
