package com.fruver.fruverapi.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    // Simulación de base de datos en memoria
    private List<String> productos = new ArrayList<>();
    private AtomicInteger idCounter = new AtomicInteger();

    // GET - listar productos
    @GetMapping
    public List<String> listarProductos() {
        return productos;
    }

    // GET por ID
    @GetMapping("/{id}")
    public String obtenerProducto(@PathVariable int id) {
        if (id < productos.size()) {
            return productos.get(id);
        }
        return "Producto no encontrado";
    }

    // POST - crear producto
    @PostMapping
    public String crearProducto(@RequestBody String producto) {
        productos.add(producto);
        return "Producto creado: " + producto;
    }

    // PUT - actualizar producto
    @PutMapping("/{id}")
    public String actualizarProducto(@PathVariable int id, @RequestBody String producto) {
        if (id < productos.size()) {
            productos.set(id, producto);
            return "Producto actualizado en ID: " + id;
        }
        return "Producto no encontrado";
    }

    // DELETE - eliminar producto
    @DeleteMapping("/{id}")
    public String eliminarProducto(@PathVariable int id) {
        if (id < productos.size()) {
            productos.remove(id);
            return "Producto eliminado ID: " + id;
        }
        return "Producto no encontrado";
    }
}