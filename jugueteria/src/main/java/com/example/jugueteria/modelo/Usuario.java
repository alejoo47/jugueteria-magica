package com.example.jugueteria.modelo;

public class Usuario {
    private int id_usuario;
    private String nombre;
    private String correo;
    private String clave;
    private String tipo;

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int u) {
        this.id_usuario = u;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String n) {
        this.nombre = n;
    }

    public String getCorreo() {
         return correo;
    }

    public void setCorreo(String c) {
        this.correo = c; 
    }
    
    public String getClave() { 
        return clave; 
    }
    
    public void setClave(String cl) { 
        this.clave = cl; 
    }
    
    public String getTipo() { 
        return tipo; 
    }

    public void setTipo(String t) { 
        this.tipo = t; 
    }
}