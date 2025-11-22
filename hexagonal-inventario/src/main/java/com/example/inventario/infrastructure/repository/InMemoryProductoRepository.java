package com.example.inventario.infrastructure.repository;

import com.example.inventario.domain.Producto;
import com.example.inventario.domain.port.ProductoRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class InMemoryProductoRepository implements ProductoRepository {

    private final Map<String, Producto> data = new HashMap<>();

    @PostConstruct
    public void init() {
        data.put("SKU-1", new Producto("SKU-1", "Teclado", "Periféricos", 10));
        data.put("SKU-2", new Producto("SKU-2", "Mouse", "Periféricos", 15));
    }

    @Override
    public Optional<Producto> buscarPorSku(String sku) {
        return Optional.ofNullable(data.get(sku));
    }

    @Override
    public Producto guardar(Producto producto) {
        data.put(producto.getSku(), producto);
        return producto;
    }

    @Override
    public List<Producto> listarTodos() {
        return data.values().stream().collect(Collectors.toList());
    }

    @Override
    public List<Producto> buscarPorNombre(String nombre) {
        return data.values().stream()
                .filter(p -> p.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Producto> buscarPorCategoria(String categoria) {
        return data.values().stream()
                .filter(p -> p.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }
}
