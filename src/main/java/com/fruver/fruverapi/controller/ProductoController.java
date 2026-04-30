package com.fruver.fruverapi.controller;

import com.fruver.fruverapi.model.Producto;
import com.fruver.fruverapi.repository.ProductoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoRepository repository;

    public ProductoController(ProductoRepository repository) {
        this.repository = repository;
    }

    // ✅ GET - Listar todos los productos
    @GetMapping
    public List<Producto> obtenerProductos() {
        return repository.findAll();
    }

    // ✅ GET - Obtener un producto por ID
    @GetMapping("/{id}")
    public Optional<Producto> obtenerProductoPorId(@PathVariable Long id) {
        return repository.findById(id);
    }

    // ✅ POST - Crear producto
    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto) {
        return repository.save(producto);
    }

    // ✅ PUT - Actualizar producto
    @PutMapping("/{id}")
    public Producto actualizarProducto(@PathVariable Long id, @RequestBody Producto producto) {
        producto.setId(id);
        return repository.save(producto);
    }

    // ✅ DELETE - Eliminar producto
    @DeleteMapping("/{id}")
    public void eliminarProducto(@PathVariable Long id) {
        repository.deleteById(id);
    }
}