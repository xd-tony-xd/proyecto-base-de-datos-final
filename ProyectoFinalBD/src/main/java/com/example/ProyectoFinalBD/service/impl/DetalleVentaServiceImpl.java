package com.example.ProyectoFinalBD.service.impl;

import com.example.ProyectoFinalBD.entity.DetalleVenta;
import com.example.ProyectoFinalBD.entity.Producto;
import com.example.ProyectoFinalBD.repository.DetalleVentaRepository;
import com.example.ProyectoFinalBD.repository.ProductoRepository;
import com.example.ProyectoFinalBD.service.DetalleVentaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DetalleVentaServiceImpl implements DetalleVentaService {

    private final DetalleVentaRepository detalleVentaRepository;
    private final ProductoRepository productoRepository;

    public DetalleVentaServiceImpl(DetalleVentaRepository detalleVentaRepository, ProductoRepository productoRepository) {
        this.detalleVentaRepository = detalleVentaRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public List<DetalleVenta> listar() {
        return detalleVentaRepository.findAll();
    }

    @Override
    public Optional<DetalleVenta> obtenerPorId(Long id) {
        return detalleVentaRepository.findById(id);
    }

    @Override
    public DetalleVenta guardar(DetalleVenta detalleVenta) {
        Producto producto = detalleVenta.getProducto();
        int stockActual = producto.getStock();
        producto.setStock(stockActual - detalleVenta.getCantidad());
        productoRepository.save(producto);

        return detalleVentaRepository.save(detalleVenta);
    }

    @Override
    public void eliminar(Long id) {
        detalleVentaRepository.deleteById(id);
    }
}
