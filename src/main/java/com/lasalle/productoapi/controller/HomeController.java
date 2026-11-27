package com.lasalle.productoapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

/** Página raíz: describe los servicios REST disponibles. */
@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, Object> inicio() {
        Map<String, Object> info = new LinkedHashMap<>();
        info.put("api", "CRUD de Productos - Spring Boot");
        info.put("GET    /api/productos", "Listar productos");
        info.put("GET    /api/productos/{id}", "Obtener producto");
        info.put("POST   /api/productos", "Crear producto");
        info.put("PUT    /api/productos/{id}", "Actualizar producto");
        info.put("DELETE /api/productos/{id}", "Eliminar producto");
        return info;
    }
}
