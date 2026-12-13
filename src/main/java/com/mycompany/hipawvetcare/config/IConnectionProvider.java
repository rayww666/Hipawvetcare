/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.hipawvetcare.config;

import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author syahrilfarhan
 */
public interface IConnectionProvider {
    Connection getConnection() throws SQLException;
}
