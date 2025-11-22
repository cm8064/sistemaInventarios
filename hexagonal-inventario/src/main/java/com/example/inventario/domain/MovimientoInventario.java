package com.example.inventario.domain;

import java.time.LocalDateTime;

public class MovimientoInventario {
    private final String id;
    private final String sku;
    private final TipoMovimiento tipo;
    private final int cantidad;
    private final LocalDateTime fechaHora;

    public MovimientoInventario(String id, String sku, TipoMovimiento tipo, int cantidad, LocalDateTime fechaHora) {
        this.id = id;
        this.sku = sku;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.fechaHora = fechaHora;
    }

    public String getId() { return id; }
    public String getSku() { return sku; }
    public TipoMovimiento getTipo() { return tipo; }
    public int getCantidad() { return cantidad; }
    public LocalDateTime getFechaHora() { return fechaHora; }
}
