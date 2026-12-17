/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.ItemResep;
import com.mycompany.hipawvetcare.model.Resep;
import java.sql.SQLException;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */
public interface IResepRepository {
    Optional<Resep> findByIdRekamMedis(int idRekamMedis) throws SQLException;
    boolean buatResep(int idRekamMedis) throws SQLException;
    boolean tambahItem(ItemResep item) throws SQLException;
}
