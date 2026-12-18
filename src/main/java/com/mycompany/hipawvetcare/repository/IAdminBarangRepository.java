package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.Barang;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author LEGION
 */
public interface IAdminBarangRepository {

    List<Barang> getAllBarang(String keyword) throws SQLException;

    boolean addBarang(Barang barang) throws SQLException;

    boolean updateBarang(Barang barang) throws SQLException;

    boolean deleteBarang(int idBarang) throws SQLException;
}
