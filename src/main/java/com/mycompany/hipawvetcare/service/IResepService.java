/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.DataFormItemResep;
import com.mycompany.hipawvetcare.model.Resep;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */
public interface IResepService {

    /**
     * Menyiapkan resep milik rekam medis (dibuat kosong jika belum ada).
     *
     * @return kosong jika rekam medis tidak bisa diubah petugas ini
     *         (tidak ada, sudah terkunci, atau milik petugas lain)
     */
    Optional<Resep> siapkanResep(int idRekamMedis, int idTenagaMedis) throws SQLException;

    /**
     * Memvalidasi lalu menyimpan satu item resep (obat tunggal).
     *
     * @return daftar pesan kesalahan; kosong berarti item tersimpan
     */
    List<String> tambahItem(int idRekamMedis, int idTenagaMedis, DataFormItemResep dataForm)
            throws SQLException;

    /**
     * Menutup input resep dan mengembalikan ringkasannya (bisa tanpa item).
     *
     * @return kosong jika rekam medis tidak bisa diubah petugas ini
     */
    Optional<Resep> tutupResep(int idRekamMedis, int idTenagaMedis) throws SQLException;
}
