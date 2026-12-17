/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.RekamMedis;
import java.sql.SQLException;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */
public interface IRekamMedisRepository {

    Optional<RekamMedis> findByIdReservasi(int idReservasi) throws SQLException;
    
    Optional<RekamMedis> findById(int idRekamMedis) throws SQLException;

    /**
     * Menyimpan rekam medis kosong berstatus DRAF.
     *
     * @return false jika reservasi tersebut sudah punya rekam medis
     */
    boolean buatDraf(RekamMedis rekamMedis) throws SQLException;

    /**
     * Menyimpan isian pemeriksaan (berat badan, hasil, diagnosis, catatan).
     * Hanya berlaku untuk rekam medis yang masih DRAF.
     *
     * @return false jika tidak ada rekam medis DRAF yang diperbarui
     */
    boolean updateIsian(RekamMedis rekamMedis) throws SQLException;
}
