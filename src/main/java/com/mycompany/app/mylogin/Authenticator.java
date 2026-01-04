package com.mycompany.app.mylogin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Authenticator {

    public boolean authenticate(String username, String password) {
        String sql = "SELECT 1 FROM usuario WHERE Username = ? AND Password = ?";

        System.out.println("=== INICIO AUTENTICACIÓN ===");
        System.out.println("Usuario ingresado: " + username);

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Log de conexión
            System.out.println("Conexión a DB exitosa");
            System.out.println("URL DB: " + conn.getMetaData().getURL());
            System.out.println("Usuario DB: " + conn.getMetaData().getUserName());

            stmt.setString(1, username);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Usuario encontrado en base de datos");
                    System.out.println("=== AUTENTICACIÓN EXITOSA ===");
                    return true;
                } else {
                    System.out.println("Usuario NO encontrado o credenciales incorrectas");
                    System.out.println("=== AUTENTICACIÓN FALLIDA ===");
                    return false;
                }
            }

        } catch (Exception e) {
            System.err.println("ERROR durante autenticación");
            e.printStackTrace();
            return false;
        }
    }
}
