package com.example.inventario.infrastructure.config;

import com.example.inventario.application.InventarioUseCase;
import com.example.inventario.domain.port.MovimientoInventarioRepository;
import com.example.inventario.domain.port.NotificacionInventarioPort;
import com.example.inventario.domain.port.ProductoRepository;
import com.example.inventario.domain.service.InventarioService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InventarioConfig {

    @Bean
    public InventarioService inventarioService(ProductoRepository productoRepository,
                                               MovimientoInventarioRepository movimientoRepository,
                                               NotificacionInventarioPort notificacionPort) {
        return new InventarioService(productoRepository, movimientoRepository, notificacionPort, 5);
    }

    @Bean
    public InventarioUseCase inventarioUseCase(InventarioService service,
                                               ProductoRepository productoRepository,
                                               MovimientoInventarioRepository movimientoRepository) {
        return new InventarioUseCase(service, productoRepository, movimientoRepository);
    }
}
