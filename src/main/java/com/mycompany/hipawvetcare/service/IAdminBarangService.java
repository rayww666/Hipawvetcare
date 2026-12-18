package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.Barang;
import com.mycompany.hipawvetcare.model.KategoriBarang;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author LEGION
 */
public interface IAdminBarangService {

    List<Barang> getAllBarang(String keyword) throws SQLException;

    boolean addBarang(String namaBarang, KategoriBarang kategoriBarang, double stok, int hargaSatuan) throws SQLException;

    boolean updateBarang(int idBarang, String namaBarang, KategoriBarang kategoriBarang, double stok, int hargaSatuan) throws SQLException;

    boolean deleteBarang(int idBarang) throws SQLException;
}
