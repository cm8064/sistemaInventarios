package com.example.inventario.infrastructure.api;

import com.example.inventario.application.InventarioUseCase;
import com.example.inventario.domain.Producto;
import com.example.inventario.infrastructure.api.dto.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/pos")
public class PosController {

    private final InventarioUseCase useCase;

    public PosController(InventarioUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("/verificar-stock")
    public ResponseEntity<VerificacionStockResponse> verificarStock(@Valid @RequestBody VentaRequest request) {
        List<ItemVentaResponse> items = new ArrayList<>();
        boolean todosDisponibles = true;

        for (ItemVentaRequest item : request.getItems()) {
            var productoOpt = useCase.consultarProducto(item.getSku());

            if (productoOpt.isEmpty()) {
                items.add(new ItemVentaResponse(
                    item.getSku(),
                    "Producto no encontrado",
                    item.getCantidad(),
                    0,
                    false,
                    "Producto no existe"
                ));
                todosDisponibles = false;
            } else {
                Producto producto = productoOpt.get();
                boolean disponible = producto.getStockActual() >= item.getCantidad();
                String mensaje = disponible
                    ? "Stock disponible"
                    : "Stock insuficiente. Disponible: " + producto.getStockActual();

                items.add(new ItemVentaResponse(
                    producto.getSku(),
                    producto.getNombre(),
                    item.getCantidad(),
                    producto.getStockActual(),
                    disponible,
                    mensaje
                ));

                if (!disponible) {
                    todosDisponibles = false;
                }
            }
        }

        return ResponseEntity.ok(new VerificacionStockResponse(todosDisponibles, items));
    }

    @PostMapping("/procesar-venta")
    public ResponseEntity<VentaResponse> procesarVenta(@Valid @RequestBody VentaRequest request) {
        try {
            List<String> skus = request.getItems().stream()
                    .map(ItemVentaRequest::getSku)
                    .collect(Collectors.toList());

            List<Integer> cantidades = request.getItems().stream()
                    .map(ItemVentaRequest::getCantidad)
                    .collect(Collectors.toList());

            List<Producto> productosActualizados = useCase.procesarVenta(skus, cantidades);

            List<ProductoResponse> productosResponse = productosActualizados.stream()
                    .map(p -> new ProductoResponse(p.getSku(), p.getNombre(), p.getCategoria(), p.getStockActual()))
                    .collect(Collectors.toList());

            return ResponseEntity.ok(new VentaResponse(
                true,
                "Venta procesada exitosamente",
                productosResponse
            ));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new VentaResponse(false, e.getMessage(), new ArrayList<>()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new VentaResponse(false, e.getMessage(), new ArrayList<>()));
        }
    }
}

