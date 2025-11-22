package com.example.inventario.infrastructure.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ItemVentaRequest {
    @NotBlank(message = "El SKU es requerido")
    private String sku;

    @Min(value = 1, message = "La cantidad debe ser mayor a 0")
    private int cantidad;

    public ItemVentaRequest() {}

    public ItemVentaRequest(String sku, int cantidad) {
        this.sku = sku;
        this.cantidad = cantidad;
    }

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
}

