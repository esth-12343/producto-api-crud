package com.lasalle.productoapi;

import com.lasalle.productoapi.model.Producto;
import com.lasalle.productoapi.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/** Carga algunos productos de ejemplo si la tabla está vacía. */
@Component
public class DataLoader implements CommandLineRunner {

    private final ProductoRepository repo;

    public DataLoader(ProductoRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() == 0) {
            repo.save(new Producto("Laptop Lenovo", 2500.0, 10));
            repo.save(new Producto("Mouse inalámbrico", 45.5, 50));
            repo.save(new Producto("Teclado mecánico", 180.0, 25));
        }
    }
}
