package com.example.jugueteria.controlador;

import com.example.jugueteria.datos.CategoriaDAO;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class CategoriaController {

    private CategoriaDAO dao = new CategoriaDAO();

    @PostMapping("/categorias")
    public String guardarCategoria(@RequestParam String nombre, 
                                   @RequestParam String descripcion,
                                   @RequestParam int orden,
                                   @RequestParam boolean estado) {
        
    int estadoInt = estado ? 1 : 0;
    
    boolean exito = dao.insertar(nombre, descripcion, orden, estadoInt);
    return exito ? "OK" : "ERROR";

    }

    @GetMapping("/listar-categorias")
    public List<Map<String, Object>> listarCategorias() {
        List<Map<String, Object>> respuesta = new ArrayList<>();
        List<Object[]> datos = dao.listar();
        
        for (Object[] fila : datos) {
            Map<String, Object> item = new HashMap<>();
            item.put("id_categoria", fila[0]);
            item.put("nombre", fila[1]);
            respuesta.add(item);
        }
        return respuesta;
    }
}