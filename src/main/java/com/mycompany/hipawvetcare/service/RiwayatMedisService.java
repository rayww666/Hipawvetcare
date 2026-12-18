/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.RiwayatKunjungan;
import com.mycompany.hipawvetcare.repository.IRiwayatMedisRepository;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author syahrilfarhan
 */
public class RiwayatMedisService implements IRiwayatMedisService {

    private final IRiwayatMedisRepository riwayatMedisRepository;

    public RiwayatMedisService(IRiwayatMedisRepository riwayatMedisRepository) {
        this.riwayatMedisRepository = riwayatMedisRepository;
    }

    @Override
    public List<RiwayatKunjungan> ambilRiwayat(int idHewan) throws SQLException {
        return riwayatMedisRepository.cariKunjungan(idHewan);
    }
}