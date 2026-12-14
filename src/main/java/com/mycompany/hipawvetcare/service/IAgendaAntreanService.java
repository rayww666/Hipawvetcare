/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.AgendaItem;
import com.mycompany.hipawvetcare.model.DetailPasien;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author syahrilfarhan
 */
public interface IAgendaAntreanService {

    /**
     * Antrean pemeriksaan hari ini.
     */
    List<AgendaItem> getAgenda() throws SQLException;

    /**
     * Mengambil pasien untuk diperiksa. Pasien terkunci bagi petugas tersebut
     * dengan membuat rekam medis DRAF.
     *
     * @return detail pasien, atau kosong jika pasien tidak bisa diperiksa
     * (tidak ada, sudah selesai, atau sudah diambil petugas lain)
     */
    Optional<DetailPasien> kunciPasien(int idReservasi, int idTenagaMedis) throws SQLException;
}
