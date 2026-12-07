/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.Hewan;
import java.util.List;
import java.sql.SQLException;
/**
 *
 * @author Ray Wishnu
 */
public interface IHewanService {
    
    boolean addHewan(Hewan hewan) throws SQLException;
    
    List<Hewan> getHewanByUserId(int idUser) throws SQLException;
}
