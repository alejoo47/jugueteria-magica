package com.example.jugueteria.datos;

import com.example.jugueteria.modelo.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {
    private String url = "jdbc:mysql://localhost:3307/jugueteria"; 
    private String user = "root";
    private String pass = ""; 

    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT p.* FROM productos p " +
                     "INNER JOIN categorias c ON p.id_categoria = c.id_categoria " +
                     "ORDER BY c.orden ASC, p.nombre ASC";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto p = new Producto();
                p.setId_producto(rs.getInt("id_producto"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
                p.setExistencias(rs.getInt("existencias"));
                p.setId_categoria(rs.getInt("id_categoria"));
                lista.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean insertar(Producto p) {
        String sql = "INSERT INTO productos (nombre, precio, existencias, id_categoria) VALUES (?, ?, ?, ?)";
        
        try (Connection con = Conexion.conectar()) {
            if (con == null) return false;
            
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, p.getNombre());
                ps.setDouble(2, p.getPrecio());
                ps.setInt(3, p.getExistencias());
                ps.setInt(4, p.getId_categoria());
                
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Producto p) {
        String sql = "UPDATE productos SET nombre=?, precio=?, existencias=?, id_categoria=? WHERE id_producto=?";
        
        try (Connection con = Conexion.conectar()) {
            if (con == null) return false;
            
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, p.getNombre());
                ps.setDouble(2, p.getPrecio());
                ps.setInt(3, p.getExistencias());
                ps.setInt(4, p.getId_categoria());
                ps.setInt(5, p.getId_producto());
                
                int filas = ps.executeUpdate();
                System.out.println("Filas actualizadas: " + filas);
                return filas > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM productos WHERE id_producto = ?";
        
        try (Connection con = Conexion.conectar()) {
            if (con == null) return false;
            
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, id);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }

    public Producto buscarPorId(int id) {
        String sql = "SELECT * FROM productos WHERE id_producto = ?";
        Producto p = null;
        
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = new Producto();
                    p.setId_producto(rs.getInt("id_producto"));
                    p.setNombre(rs.getString("nombre"));
                    p.setPrecio(rs.getDouble("precio"));
                    p.setExistencias(rs.getInt("existencias"));
                    p.setId_categoria(rs.getInt("id_categoria"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar: " + e.getMessage());
        }
        return p;
    }
}