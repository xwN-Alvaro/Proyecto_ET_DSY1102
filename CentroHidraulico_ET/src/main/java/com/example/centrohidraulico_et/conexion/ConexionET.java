package com.example.centrohidraulico_et.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionET {
    private static final String URL = "jdbc:mysql://localhost:3306/centro-hidraulico";
    private static final String USUARIO = "root";
    private static final String CLAVE = "system";

    private ConexionET() {
    }
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}