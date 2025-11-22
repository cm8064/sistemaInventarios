package com.example.inventario.infrastructure.api;

import com.example.inventario.application.InventarioUseCase;
import com.example.inventario.domain.Producto;
import com.example.inventario.infrastructure.api.dto.MovimientoRequest;
import com.example.inventario.infrastructure.api.dto.ProductoResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stock")
public class StockController {

    private final InventarioUseCase useCase;

    public StockController(InventarioUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("/entrada")
    public ResponseEntity<ProductoResponse> entrada(@Valid @RequestBody MovimientoRequest request) {
        Producto p = useCase.entrada(request.getSku(), request.getCantidad());
        return ResponseEntity.ok(new ProductoResponse(p.getSku(), p.getNombre(), p.getCategoria(), p.getStockActual()));
    }

    @PostMapping("/salida")
    public ResponseEntity<ProductoResponse> salida(@Valid @RequestBody MovimientoRequest request) {
        Producto p = useCase.salida(request.getSku(), request.getCantidad());
        return ResponseEntity.ok(new ProductoResponse(p.getSku(), p.getNombre(), p.getCategoria(), p.getStockActual()));
    }
}

