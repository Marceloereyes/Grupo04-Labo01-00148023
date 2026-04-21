package com.server.app.practice.repositories;

import com.server.app.practice.common.ListaProductos;
import com.server.app.practice.model.Producto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ProductRepository {
    private final ListaProductos listaProductos;

    public List<Producto> findAll() {
        return listaProductos.getProducts();
    }
}