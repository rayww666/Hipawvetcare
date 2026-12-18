/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Ray Wishnu
 */
public class DatabaseConnection {

    public static final String URL = "jdbc:mysql://localhost:3306/db_hipaw_vetcare";

    public static final String USER = "root";
    public static final String PASS = "";

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(
                URL, USER, PASS
        );
    }
}
