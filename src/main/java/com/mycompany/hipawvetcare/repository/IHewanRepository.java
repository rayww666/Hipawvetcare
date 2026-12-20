/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.Hewan;
import java.util.List;
import java.sql.SQLException;

/**
 *
 * @author Ray Wishnu
 */
public interface IHewanRepository {

    boolean addHewan(Hewan hewan) throws SQLException;

    List<Hewan> getHewanByUserId(int idUser) throws SQLException;

    boolean deleteHewan(int idHewan, int idUser) throws SQLException;

    boolean hasReservations(int idHewan) throws SQLException;

    boolean findHewan(String nama, int idUser) throws SQLException;
}
