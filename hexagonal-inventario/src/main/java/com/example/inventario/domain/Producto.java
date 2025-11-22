package com.example.inventario.domain;

public class Producto {
    private final String sku;
    private final String nombre;
    private final String categoria;
    private final int stockActual;

    public Producto(String sku, String nombre, String categoria, int stockActual) {
        this.sku = sku;
        this.nombre = nombre;
        this.categoria = categoria;
        this.stockActual = stockActual;
    }

    public String getSku() { return sku; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public int getStockActual() { return stockActual; }

    public Producto aplicarEntrada(int cantidad) {
        return new Producto(sku, nombre, categoria, stockActual + cantidad);
    }

    public Producto aplicarSalida(int cantidad) {
        if (cantidad > stockActual) {
            throw new IllegalStateException("Stock insuficiente para salida");
        }
        return new Producto(sku, nombre, categoria, stockActual - cantidad);
    }
}
