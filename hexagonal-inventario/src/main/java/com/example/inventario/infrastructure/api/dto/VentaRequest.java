package com.example.inventario.infrastructure.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class VentaRequest {
    @NotEmpty(message = "La venta debe contener al menos un producto")
    @Valid
    private List<ItemVentaRequest> items;

    public VentaRequest() {}

    public VentaRequest(List<ItemVentaRequest> items) {
        this.items = items;
    }

    public List<ItemVentaRequest> getItems() { return items; }
    public void setItems(List<ItemVentaRequest> items) { this.items = items; }
}

