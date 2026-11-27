package com.lasalle.productoapi.repository;

import com.lasalle.productoapi.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
