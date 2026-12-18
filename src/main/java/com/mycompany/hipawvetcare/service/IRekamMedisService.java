/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.DataFormRekamMedis;
import com.mycompany.hipawvetcare.model.RekamMedis;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */
public interface IRekamMedisService {

    Optional<RekamMedis> siapkanForm(int idReservasi, int idTenagaMedis) throws SQLException;

    List<String> validasiKelengkapan(DataFormRekamMedis dataForm);

    boolean simpanDraf(int idReservasi, int idTenagaMedis, DataFormRekamMedis dataForm)
            throws SQLException;
    
    List<String> kunci(int idRekamMedis, int idTenagaMedis) throws SQLException;
}
