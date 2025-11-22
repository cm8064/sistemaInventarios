package com.example.inventario.infrastructure.api;

import com.example.inventario.application.InventarioUseCase;
import com.example.inventario.domain.Producto;
import com.example.inventario.infrastructure.api.dto.MovimientoResponse;
import com.example.inventario.infrastructure.api.dto.ProductoResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/existencias")
public class ExistenciasController {

    private final InventarioUseCase useCase;

    public ExistenciasController(InventarioUseCase useCase) {
        this.useCase = useCase;
    }

    @GetMapping("/status")
    public ResponseEntity<String> status() {
        return ResponseEntity.ok("Aplicacion funcionando correctamente");
    }

    @GetMapping("/productos")
    public ResponseEntity<List<ProductoResponse>> listarProductos() {
        List<ProductoResponse> productos = useCase.listarProductos().stream()
                .map(p -> new ProductoResponse(p.getSku(), p.getNombre(), p.getCategoria(), p.getStockActual()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/productos/{sku}")
    public ResponseEntity<ProductoResponse> consultarProducto(@PathVariable String sku) {
        return useCase.consultarProducto(sku)
                .map(p -> ResponseEntity.ok(new ProductoResponse(p.getSku(), p.getNombre(), p.getCategoria(), p.getStockActual())))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/productos/buscar")
    public ResponseEntity<List<ProductoResponse>> buscarProductos(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String categoria) {
        List<Producto> productos;

        if (nombre != null && !nombre.isEmpty()) {
            productos = useCase.buscarProductosPorNombre(nombre);
        } else if (categoria != null && !categoria.isEmpty()) {
            productos = useCase.buscarProductosPorCategoria(categoria);
        } else {
            productos = useCase.listarProductos();
        }

        List<ProductoResponse> response = productos.stream()
                .map(p -> new ProductoResponse(p.getSku(), p.getNombre(), p.getCategoria(), p.getStockActual()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/productos/{sku}/movimientos")
    public ResponseEntity<List<MovimientoResponse>> consultarMovimientos(@PathVariable String sku) {
        List<MovimientoResponse> movimientos = useCase.consultarMovimientos(sku).stream()
                .map(m -> new MovimientoResponse(m.getId(), m.getSku(), m.getTipo(), m.getCantidad(), m.getFechaHora()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(movimientos);
    }
}

