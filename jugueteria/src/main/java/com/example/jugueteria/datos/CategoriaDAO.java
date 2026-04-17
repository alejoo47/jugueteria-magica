package com.example.jugueteria.datos; 

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {
    private String url = "jdbc:mysql://localhost:3307/jugueteria"; 
    private String user = "root";
    private String pass = ""; 

    public boolean insertar(String nombre, String descripcion, int orden, int estado) {
        String sql = "INSERT INTO categorias (nombre, descripcion, estado, orden) VALUES (?, ?, ?, ?)";
        try (Connection con = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.setInt(3, estado);
            ps.setInt(4, orden);
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Object[]> listar() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT id_categoria, nombre FROM categorias WHERE estado = 1 ORDER BY orden ASC";
        try (Connection con = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                lista.add(new Object[]{ rs.getInt("id_categoria"), rs.getString("nombre") });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}