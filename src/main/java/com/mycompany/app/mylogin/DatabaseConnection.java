/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.app.mylogin;

/**
 *
 * @author Ruben Rivera
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/logindb";
    private static final String USER = "rubenriverab94"; // usuario de MySQL
    private static final String PASSWORD = "Rarb1890$"; // contraseña de MySQL

    public static Connection getConnection() throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✔ MySQL Driver cargado correctamente");
        } catch (ClassNotFoundException e) {
            System.err.println("✖ MySQL Driver NO encontrado");
            throw new SQLException("Driver MySQL no encontrado", e);
        }

        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/logindb",
            USER,
            PASSWORD
        );
    }    
}
