package com.fruver.fruverapi.repository;

import com.fruver.fruverapi.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}