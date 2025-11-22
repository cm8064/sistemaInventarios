package com.example.inventario.domain.port;

import com.example.inventario.domain.Producto;

public interface NotificacionInventarioPort {
    void notificarStockBajo(Producto producto);
}
