package com.example.inventario.infrastructure.api.dto;

public class ItemVentaResponse {
    private String sku;
    private String nombre;
    private int cantidadSolicitada;
    private int stockDisponible;
    private boolean disponible;
    private String mensaje;

    public ItemVentaResponse(String sku, String nombre, int cantidadSolicitada, int stockDisponible, boolean disponible, String mensaje) {
        this.sku = sku;
        this.nombre = nombre;
        this.cantidadSolicitada = cantidadSolicitada;
        this.stockDisponible = stockDisponible;
        this.disponible = disponible;
        this.mensaje = mensaje;
    }

    public String getSku() { return sku; }
    public String getNombre() { return nombre; }
    public int getCantidadSolicitada() { return cantidadSolicitada; }
    public int getStockDisponible() { return stockDisponible; }
    public boolean isDisponible() { return disponible; }
    public String getMensaje() { return mensaje; }
}

