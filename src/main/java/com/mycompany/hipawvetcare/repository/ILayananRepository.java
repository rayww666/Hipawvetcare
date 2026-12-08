/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.Layanan;

import java.util.List;
import java.sql.SQLException;

/**
 *
 * @author Ray Wishnu
 */
public interface ILayananRepository {
    
    boolean addLayanan(Layanan layanan) throws SQLException;
    
    List<Layanan> getAllLayanan() throws SQLException;
    
    Layanan findByNamaLayanan(String namaLayanan) throws SQLException;
}
