package com.example.inventario.infrastructure.repository;

import com.example.inventario.domain.MovimientoInventario;
import com.example.inventario.domain.port.MovimientoInventarioRepository;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class InMemoryMovimientoInventarioRepository implements MovimientoInventarioRepository {

    private final Map<String, MovimientoInventario> data = new HashMap<>();

    @Override
    public MovimientoInventario guardar(MovimientoInventario movimiento) {
        data.put(movimiento.getId(), movimiento);
        return movimiento;
    }

    @Override
    public List<MovimientoInventario> buscarPorSku(String sku) {
        return data.values().stream()
                .filter(m -> m.getSku().equals(sku))
                .collect(Collectors.toList());
    }
}
