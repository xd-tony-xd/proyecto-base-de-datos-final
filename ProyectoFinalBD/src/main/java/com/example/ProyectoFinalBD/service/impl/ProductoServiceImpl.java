package com.example.ProyectoFinalBD.service.impl;

import com.example.ProyectoFinalBD.entity.Producto;
import com.example.ProyectoFinalBD.repository.ProductoRepository;
import com.example.ProyectoFinalBD.service.ProductoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    @Override
    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

    @Override
    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    @Override
    public Producto editar(Long id, Producto productoActualizado) {
        Optional<Producto> optional = productoRepository.findById(id);
        if(optional.isEmpty()) return null;

        Producto producto = optional.get();
        producto.setNombre(productoActualizado.getNombre());
        producto.setDescripcion(productoActualizado.getDescripcion());
        producto.setImagen(productoActualizado.getImagen());
        producto.setPrecioCompra(productoActualizado.getPrecioCompra());
        producto.setPrecioVenta(productoActualizado.getPrecioVenta());
        producto.setStock(productoActualizado.getStock());
        producto.setEstado(productoActualizado.getEstado());
        producto.setCategoria(productoActualizado.getCategoria());
        return productoRepository.save(producto);
    }

    @Override
    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
}
