/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.controller;

import com.mycompany.hipawvetcare.service.ILayananService;
import com.mycompany.hipawvetcare.model.Layanan;

import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Ray Wishnu
 */
public class LayananController {
    
    private final ILayananService layananService;
    
    public LayananController(ILayananService layananService){
        this.layananService = layananService;
    }
    
    public boolean addLayanan(Layanan layanan) throws SQLException{
        return layananService.addLayanan(layanan);
    }
    
    public List<Layanan> getAllLayanan() throws SQLException{
        return layananService.getAllLayanan();
    }
    
    public Layanan findByNamaLayanan(String namaLayanan) throws SQLException{
        return layananService.findByNamaLayanan(namaLayanan);
    }
}
