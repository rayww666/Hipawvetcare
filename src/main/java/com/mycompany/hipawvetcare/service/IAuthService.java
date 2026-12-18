/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.service;

import com.mycompany.hipawvetcare.model.User;
import java.sql.SQLException;

/**
 *
 * @author Ray Wishnu
 */
public interface IAuthService {

    boolean register(String name, String username, String email, String password) throws SQLException;

    User login(String username, String password) throws SQLException;
    
    User findByEmail(String email) throws SQLException;
    
    boolean resetPassword(int idUser, String password) throws SQLException;
}
