/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.RiwayatKunjungan;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author syahrilfarhan
 */
public interface IRiwayatMedisRepository {

    /**
     * Kunjungan lama sebuah hewan (hanya rekam medis TERKUNCI), terbaru lebih dulu.
     */
    List<RiwayatKunjungan> cariKunjungan(int idHewan) throws SQLException;
}
