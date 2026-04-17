package com.example.jugueteria.modelo;

public class Producto {
    private int id_producto;
    private String nombre;
    private double precio;
    private int existencias;
    private int id_categoria;

    public Producto() {

    }
    
    public int getId_producto() {
        return id_producto; 
    }
    
    public void setId_producto(int id) {
        this.id_producto = id; 
    }

    public String getNombre() {
        return nombre; 
    }
        
    public void setNombre(String n) {
        this.nombre = n; 
    }
    
    public double getPrecio() {
        return precio; 
    }
    
    public void setPrecio(double p) {
        this.precio = p; 
    }

    public int getExistencias() {
        return existencias; 
    }

    public void setExistencias(int e) {
        this.existencias = e; 
    }

    public int getId_categoria() {
        return id_categoria;
    }

    public void setId_categoria(int c) {
        this.id_categoria = c;
    }
    
    public void producto() {
        
    }

    public Producto(String nombre, double precio, int existencias, int id_categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.existencias = existencias;
        this.id_categoria = id_categoria;
    }

}