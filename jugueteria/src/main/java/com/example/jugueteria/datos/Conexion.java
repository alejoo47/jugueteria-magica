package com.example.jugueteria.datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String DATABASE = "jugueteria";
    
    private static final String URL = "jdbc:mysql://localhost:3307/" + DATABASE + "?serverTimezone=UTC&useSSL=false";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection conectar() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Conexión Exitosa a " + DATABASE);
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el Driver de MySQL");
        } catch (SQLException e) {
            System.out.println("Error SQL: " + e.getMessage());
        }
        return con;
    }
}
   