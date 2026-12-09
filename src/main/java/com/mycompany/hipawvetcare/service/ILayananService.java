/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.Layanan;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Ray Wishnu
 */
public interface ILayananService {

    boolean addLayanan(Layanan layanan) throws SQLException;

    List<Layanan> getAllLayanan() throws SQLException;

    Layanan findByNamaLayanan(String namaLayanan) throws SQLException;
}
