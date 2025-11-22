package com.example.inventario.application;

import com.example.inventario.domain.MovimientoInventario;
import com.example.inventario.domain.Producto;
import com.example.inventario.domain.port.MovimientoInventarioRepository;
import com.example.inventario.domain.port.ProductoRepository;
import com.example.inventario.domain.service.InventarioService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InventarioUseCase {

    private final InventarioService service;
    private final ProductoRepository productoRepository;
    private final MovimientoInventarioRepository movimientoRepository;

    public InventarioUseCase(InventarioService service,
                            ProductoRepository productoRepository,
                            MovimientoInventarioRepository movimientoRepository) {
        this.service = service;
        this.productoRepository = productoRepository;
        this.movimientoRepository = movimientoRepository;
    }

    public Producto entrada(String sku, int cantidad) {
        return service.registrarEntrada(sku, cantidad);
    }

    public Producto salida(String sku, int cantidad) {
        return service.registrarSalida(sku, cantidad);
    }

    public List<Producto> listarProductos() {
        return productoRepository.listarTodos();
    }

    public Optional<Producto> consultarProducto(String sku) {
        return productoRepository.buscarPorSku(sku);
    }

    public List<MovimientoInventario> consultarMovimientos(String sku) {
        return movimientoRepository.buscarPorSku(sku);
    }

    public List<Producto> buscarProductosPorNombre(String nombre) {
        return productoRepository.buscarPorNombre(nombre);
    }

    public List<Producto> buscarProductosPorCategoria(String categoria) {
        return productoRepository.buscarPorCategoria(categoria);
    }

    public List<Producto> verificarDisponibilidadStock(List<String> skus, List<Integer> cantidades) {
        List<Producto> productos = new ArrayList<>();
        for (int i = 0; i < skus.size(); i++) {
            String sku = skus.get(i);
            int cantidad = cantidades.get(i);
            Optional<Producto> productoOpt = productoRepository.buscarPorSku(sku);
            if (productoOpt.isPresent()) {
                productos.add(productoOpt.get());
            }
        }
        return productos;
    }

    public List<Producto> procesarVenta(List<String> skus, List<Integer> cantidades) {
        List<Producto> productosActualizados = new ArrayList<>();
        for (int i = 0; i < skus.size(); i++) {
            String sku = skus.get(i);
            int cantidad = cantidades.get(i);
            Producto producto = salida(sku, cantidad);
            productosActualizados.add(producto);
        }
        return productosActualizados;
    }
}
