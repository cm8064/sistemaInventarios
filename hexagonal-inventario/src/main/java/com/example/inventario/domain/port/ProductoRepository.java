package com.example.inventario.domain.port;

import com.example.inventario.domain.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository {
    Optional<Producto> buscarPorSku(String sku);
    Producto guardar(Producto producto);
    List<Producto> listarTodos();
    List<Producto> buscarPorNombre(String nombre);
    List<Producto> buscarPorCategoria(String categoria);
}
