package com.example.inventario.infrastructure.api.dto;

public class ProductoResponse {

    private String sku;
    private String nombre;
    private String categoria;
    private int stockActual;

    public ProductoResponse(String sku, String nombre, String categoria, int stockActual) {
        this.sku = sku;
        this.nombre = nombre;
        this.categoria = categoria;
        this.stockActual = stockActual;
    }

    public String getSku() { return sku; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public int getStockActual() { return stockActual; }
}
