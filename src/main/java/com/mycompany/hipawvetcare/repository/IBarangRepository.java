/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.Barang;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */
public interface IBarangRepository {
    List<Barang> getDaftarObat(String kata) throws SQLException;
    Optional<Barang> findObatById(int idBarang) throws SQLException;   
}
