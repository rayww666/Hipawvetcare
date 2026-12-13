/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.config;

import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author syahrilfarhan
 */
public class DefaultConnectionProvider implements IConnectionProvider {

    @Override
    public Connection getConnection() throws SQLException {
        return DatabaseConnection.getConnection();
    }
}
