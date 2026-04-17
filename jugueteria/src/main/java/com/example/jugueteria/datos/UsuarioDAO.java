package com.example.jugueteria.datos;

import com.example.jugueteria.modelo.Usuario; 
import java.sql.*;

public class UsuarioDAO {

    public String validarYObtenerNombre(String correo, String clave) {
    String sql = "SELECT nombre FROM usuarios WHERE correo = ? AND clave = ?";
    try (Connection con = Conexion.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, correo);
        ps.setString(2, clave);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getString("nombre");
            }
        }
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
    return null;
}

    public boolean insertar(Usuario u) {
        String sql = "INSERT INTO usuarios (nombre, correo, clave, tipo) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setString(3, u.getClave());
            ps.setString(4, u.getTipo());
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar usuario: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}