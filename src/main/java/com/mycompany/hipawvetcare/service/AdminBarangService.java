package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.Barang;
import com.mycompany.hipawvetcare.model.KategoriBarang;
import com.mycompany.hipawvetcare.repository.IAdminBarangRepository;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author LEGION
 */
public class AdminBarangService implements IAdminBarangService {

    private final IAdminBarangRepository adminBarangRepository;

    public AdminBarangService(IAdminBarangRepository adminBarangRepository) {
        this.adminBarangRepository = adminBarangRepository;
    }

    @Override
    public List<Barang> getAllBarang(String keyword) throws SQLException {
        return adminBarangRepository.getAllBarang(keyword);
    }

    @Override
    public boolean addBarang(String namaBarang, KategoriBarang kategoriBarang, double stok, int hargaSatuan) throws SQLException {
        if (!cekKelayakan(namaBarang, kategoriBarang, stok, hargaSatuan)) {
            return false;
        }
        Barang barang = new Barang(0, namaBarang.trim(), kategoriBarang, stok, hargaSatuan);
        return adminBarangRepository.addBarang(barang);
    }

    @Override
    public boolean updateBarang(int idBarang, String namaBarang, KategoriBarang kategoriBarang, double stok, int hargaSatuan) throws SQLException {
        if (idBarang <= 0 || !cekKelayakan(namaBarang, kategoriBarang, stok, hargaSatuan)) {
            return false;
        }
        Barang barang = new Barang(idBarang, namaBarang.trim(), kategoriBarang, stok, hargaSatuan);
        return adminBarangRepository.updateBarang(barang);
    }

    @Override
    public boolean deleteBarang(int idBarang) throws SQLException {
        if (idBarang <= 0) {
            return false;
        }
        return adminBarangRepository.deleteBarang(idBarang);
    }

    private boolean cekKelayakan(String namaBarang, KategoriBarang kategoriBarang, double stok, int hargaSatuan) {
        return namaBarang != null
                && !namaBarang.isBlank()
                && kategoriBarang != null
                && stok >= 0
                && hargaSatuan >= 0;
    }
}
