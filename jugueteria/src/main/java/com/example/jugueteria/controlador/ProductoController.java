package com.example.jugueteria.controlador;

import com.example.jugueteria.modelo.Producto;
import com.example.jugueteria.datos.ProductoDAO;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductoController {

    @GetMapping("/listar-productos")
    public List<Producto> listar() {
        return new ProductoDAO().listar();
    }

    @GetMapping("/productos/{id}")
    public Producto obtenerPorId(@PathVariable int id) {
        return new ProductoDAO().buscarPorId(id);
    }

    @PostMapping("/productos")
    public String guardar(@RequestParam String nombre, 
                          @RequestParam double precio, 
                          @RequestParam int existencias, 
                          @RequestParam int id_categoria) {
        
        Producto p = new Producto(nombre, precio, existencias, id_categoria);
        return new ProductoDAO().insertar(p) ? "OK" : "error";
    }

    @PutMapping("/productos")
    public String actualizar(@RequestParam int id_producto,
                             @RequestParam String nombre, 
                             @RequestParam double precio, 
                             @RequestParam int existencias, 
                             @RequestParam int id_categoria) {
        
        Producto p = new Producto(nombre, precio, existencias, id_categoria);
        p.setId_producto(id_producto);
        return new ProductoDAO().actualizar(p) ? "Ok" : "error";
    }

    @DeleteMapping("/productos/{id}")
    public String eliminar(@PathVariable int id) {
        return new ProductoDAO().eliminar(id) ? "Ok" : "error";
    }

    @PostMapping("/realizar-venta")
    public String realizarVenta(@RequestParam int id_producto, @RequestParam int cantidad) {
    ProductoDAO dao = new ProductoDAO();
    Producto p = dao.buscarPorId(id_producto);
    
    if (p != null && p.getExistencias() >= cantidad) {
        p.setExistencias(p.getExistencias() - cantidad);
        return dao.actualizar(p) ? "Ok" : "Error al actualizar";
    }
    return "Stock insuficiente";
}
}