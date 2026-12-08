/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.Layanan;
import com.mycompany.hipawvetcare.repository.ILayananRepository;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Ray Wishnu
 */
public class LayananService implements ILayananService {

    private final ILayananRepository layananRepository;

    public LayananService(ILayananRepository layananRepository) {
        this.layananRepository = layananRepository;
    }

    @Override
    public boolean addLayanan(Layanan layanan) throws SQLException {

        if (layananRepository.findByNamaLayanan(layanan.getNamaLayanan()) != null) {
            return false;
        }

        return layananRepository.addLayanan(layanan);
    }

    @Override
    public List<Layanan> getAllLayanan() throws SQLException {
        return layananRepository.getAllLayanan();
    }
    
    @Override
    public Layanan findByNamaLayanan(String namaLayanan) throws SQLException{
        return layananRepository.findByNamaLayanan(namaLayanan);
    }

}
