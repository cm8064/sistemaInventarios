package com.example.inventario.infrastructure.api.dto;

import com.example.inventario.domain.TipoMovimiento;

import java.time.LocalDateTime;

public class MovimientoResponse {
    private String id;
    private String sku;
    private TipoMovimiento tipo;
    private int cantidad;
    private LocalDateTime fechaHora;

    public MovimientoResponse(String id, String sku, TipoMovimiento tipo, int cantidad, LocalDateTime fechaHora) {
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

