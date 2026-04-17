package com.example.jugueteria.controlador;

import com.example.jugueteria.datos.UsuarioDAO;
import com.example.jugueteria.modelo.Usuario;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UsuarioController {

    @PostMapping("/login")
    public String login(@RequestParam String correo, @RequestParam String clave) {
    String nombre = new UsuarioDAO().validarYObtenerNombre(correo, clave);
    return (nombre != null) ? nombre : "Error";
}

    @PostMapping("/usuarios")
    public String registrar(@RequestParam String nombre, @RequestParam String correo, @RequestParam String clave) {
        Usuario u = new Usuario();
        u.setNombre(nombre);
        u.setCorreo(correo);
        u.setClave(clave);
        u.setTipo("admin");
        return new UsuarioDAO().insertar(u) ? "Ok" : "Error";
    }
}