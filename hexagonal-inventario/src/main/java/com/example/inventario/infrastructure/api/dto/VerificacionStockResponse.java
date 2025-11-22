package com.example.inventario.infrastructure.api.dto;

import java.util.List;

public class VerificacionStockResponse {
    private boolean todosDisponibles;
    private List<ItemVentaResponse> items;

    public VerificacionStockResponse(boolean todosDisponibles, List<ItemVentaResponse> items) {
        this.todosDisponibles = todosDisponibles;
        this.items = items;
    }

    public boolean isTodosDisponibles() { return todosDisponibles; }
    public List<ItemVentaResponse> getItems() { return items; }
}

