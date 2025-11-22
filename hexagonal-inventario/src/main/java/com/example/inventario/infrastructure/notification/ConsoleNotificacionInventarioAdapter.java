package com.example.inventario.infrastructure.notification;

import com.example.inventario.domain.Producto;
import com.example.inventario.domain.port.NotificacionInventarioPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class ConsoleNotificacionInventarioAdapter implements NotificacionInventarioPort {

    private static final Logger log = LoggerFactory.getLogger(ConsoleNotificacionInventarioAdapter.class);

    @Override
    public void notificarStockBajo(Producto producto) {
        log.warn("ALERTA: Stock bajo para producto {} ({} unidades)", producto.getSku(), producto.getStockActual());
    }
}
