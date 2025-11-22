package com.example.inventario.domain.port;

import com.example.inventario.domain.MovimientoInventario;

import java.util.List;

public interface MovimientoInventarioRepository {
    MovimientoInventario guardar(MovimientoInventario movimiento);
    List<MovimientoInventario> buscarPorSku(String sku);
}
