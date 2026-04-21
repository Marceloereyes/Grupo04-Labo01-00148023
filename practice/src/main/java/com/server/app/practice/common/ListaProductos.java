package com.server.app.practice.common;

import com.server.app.practice.model.Producto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ListaProductos {
    private final List<Producto> products;

    public ListaProductos() {
        this.products = new ArrayList<>();

        this.products.add(Producto.builder()
                .id(Long.valueOf(1))
                .nombre("Laptop")
                .precio(850.50)
                .build());

        this.products.add(Producto.builder()
                .id(Long.valueOf(2))
                .nombre("Mouse")
                .precio(19.99)
                .build());

        this.products.add(Producto.builder()
                .id(Long.valueOf(3))
                .nombre("Teclado")
                .precio(45.00)
                .build());

        this.products.add(Producto.builder()
                .id(Long.valueOf(4))
                .nombre("Monitor")
                .precio(199.90)
                .build());
    }

    public List<Producto> getProducts() {
        return products;
    }
}