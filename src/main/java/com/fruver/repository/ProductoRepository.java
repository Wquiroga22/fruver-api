package com.fruver.fruverapi.repository;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductoRepository {

    private final List<String> productos = new ArrayList<>();

    // Listar todos
    public List<String> findAll() {
        return productos;
    }

    // Buscar por ID (posición en lista)
    public String findById(int id) {
        if (id >= 0 && id < productos.size()) {
            return productos.get(id);
        }
        return null;
    }

    // Guardar producto
    public String save(String producto) {
        productos.add(producto);
        return producto;
    }

    // Actualizar producto
    public String update(int id, String producto) {
        if (id >= 0 && id < productos.size()) {
            productos.set(id, producto);
            return producto;
        }
        return null;
    }

    // Eliminar producto
    public boolean delete(int id) {
        if (id >= 0 && id < productos.size()) {
            productos.remove(id);
            return true;
        }
        return false;
    }
}