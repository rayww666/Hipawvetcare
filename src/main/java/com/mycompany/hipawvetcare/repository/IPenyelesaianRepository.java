/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.RekamMedis;
import java.sql.SQLException;

/**
 *
 * @author syahrilfarhan
 */
public interface IPenyelesaianRepository {

    /**
     * Mengunci rekam medis dan menandai reservasinya SELESAI dalam satu transaksi:
     * keduanya berhasil bersama atau tidak ada yang berubah.
     *
     * @param rekamMedis rekam medis yang sudah dikunci di memori (status TERKUNCI, waktu selesai terisi)
     * @return false jika rekam medis bukan lagi DRAF atau reservasi tidak lagi bisa diselesaikan
     * @throws java.sql.SQLException
     */
    boolean selesaikanPemeriksaan(RekamMedis rekamMedis) throws SQLException;
}
