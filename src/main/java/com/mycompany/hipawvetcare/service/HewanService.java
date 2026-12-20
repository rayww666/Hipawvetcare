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
    public boolean addHewan(String nama, String jenis, String ras, int umur, int idUser) throws SQLException {

        if (hewanRepository.findHewan(nama, idUser)) {
            return false;
        }

        Hewan hewan = new Hewan(
                0,
                nama,
                jenis,
                ras,
                umur,
                idUser
        );

        return hewanRepository.addHewan(hewan);
    }

    @Override
    public List<Hewan> getHewanByUserId(int idUser) throws SQLException {
        return hewanRepository.getHewanByUserId(idUser);
    }

    @Override
    public boolean deleteHewan(int idHewan, int idUser) throws SQLException {
        if (hewanRepository.hasReservations(idHewan)) {
            throw new IllegalStateException(
                    "Cannot delete an animal that has reservation history."
            );
        }

        return hewanRepository.deleteHewan(idHewan, idUser);
    }
}
