/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.Hewan;
import com.mycompany.hipawvetcare.repository.IHewanRepository;
import java.util.List;
import java.sql.SQLException;

/**
 *
 * @author Ray Wishnu
 */
public class HewanService implements IHewanService {

    private final IHewanRepository hewanRepository;

    public HewanService(IHewanRepository hewanRepository) {
        this.hewanRepository = hewanRepository;
    }

    @Override
    public boolean addHewan(Hewan hewan) throws SQLException {
        return hewanRepository.addHewan(hewan);
    }

    @Override
    public List<Hewan> getHewanByUserId(int idUser) throws SQLException {
        return hewanRepository.getHewanByUserId(idUser);
    }
}
