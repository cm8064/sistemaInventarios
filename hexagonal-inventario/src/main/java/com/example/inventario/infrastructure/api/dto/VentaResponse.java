package com.example.inventario.infrastructure.api.dto;

import java.util.List;

public class VentaResponse {
    private boolean exitosa;
    private String mensaje;
    private List<ProductoResponse> productosActualizados;

    public VentaResponse(boolean exitosa, String mensaje, List<ProductoResponse> productosActualizados) {
        this.exitosa = exitosa;
        this.mensaje = mensaje;
        this.productosActualizados = productosActualizados;
    }

    public boolean isExitosa() { return exitosa; }
    public String getMensaje() { return mensaje; }
    public List<ProductoResponse> getProductosActualizados() { return productosActualizados; }
}

