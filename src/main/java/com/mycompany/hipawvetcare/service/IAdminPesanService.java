package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.Percakapan;
import com.mycompany.hipawvetcare.model.Pesan;
import com.mycompany.hipawvetcare.model.User;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author LEGION
 */
public interface IAdminPesanService {

    List<User> getDaftarPelanggan() throws SQLException;

    List<Percakapan> getAllPercakapan() throws SQLException;

    boolean createPercakapan(int idPelanggan) throws SQLException;

    List<Pesan> getPesanByPercakapan(int idPercakapan) throws SQLException;

    boolean kirimBalasan(Percakapan percakapan, User staff, String isiPesan) throws SQLException;

    boolean tutupPercakapan(int idPercakapan) throws SQLException;
}
