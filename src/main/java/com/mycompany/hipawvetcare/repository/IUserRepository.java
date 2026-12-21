/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.repository;

import com.mycompany.hipawvetcare.model.User;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Ray Wishnu
 */
public interface IUserRepository {

    boolean registerUser(User user) throws SQLException;

    User findByUsername(String username) throws SQLException;

    User findByEmail(String email) throws SQLException;

    boolean resetPassword(int idUser, String password) throws SQLException;
    
    public List<User> findAll() throws SQLException;
}
