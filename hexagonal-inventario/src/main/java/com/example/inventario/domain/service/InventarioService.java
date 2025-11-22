package com.example.inventario.domain.service;

import com.example.inventario.domain.*;
import com.example.inventario.domain.port.MovimientoInventarioRepository;
import com.example.inventario.domain.port.NotificacionInventarioPort;
import com.example.inventario.domain.port.ProductoRepository;

import java.time.LocalDateTime;
import java.util.UUID;

public class InventarioService {

    private final ProductoRepository productoRepository;
    private final MovimientoInventarioRepository movimientoRepository;
    private final NotificacionInventarioPort notificacionPort;

    private final int umbralStockBajo;

    public InventarioService(ProductoRepository productoRepository,
                             MovimientoInventarioRepository movimientoRepository,
                             NotificacionInventarioPort notificacionPort,
                             int umbralStockBajo) {
        this.productoRepository = productoRepository;
        this.movimientoRepository = movimientoRepository;
        this.notificacionPort = notificacionPort;
        this.umbralStockBajo = umbralStockBajo;
    }

    public Producto registrarEntrada(String sku, int cantidad) {
        Producto producto = productoRepository.buscarPorSku(sku)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

        Producto actualizado = producto.aplicarEntrada(cantidad);
        productoRepository.guardar(actualizado);

        movimientoRepository.guardar(new MovimientoInventario(
                UUID.randomUUID().toString(),
                sku,
                TipoMovimiento.ENTRADA,
                cantidad,
                LocalDateTime.now()
        ));

        return actualizado;
    }

    public Producto registrarSalida(String sku, int cantidad) {
        Producto producto = productoRepository.buscarPorSku(sku)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

        Producto actualizado = producto.aplicarSalida(cantidad);
        productoRepository.guardar(actualizado);

        movimientoRepository.guardar(new MovimientoInventario(
                UUID.randomUUID().toString(),
                sku,
                TipoMovimiento.SALIDA,
                cantidad,
                LocalDateTime.now()
        ));

        if (actualizado.getStockActual() <= umbralStockBajo) {
            notificacionPort.notificarStockBajo(actualizado);
        }

        return actualizado;
    }
}
