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
    
    boolean register(User user) throws SQLException;
    
    User login(String username, String password) throws SQLException;
}
