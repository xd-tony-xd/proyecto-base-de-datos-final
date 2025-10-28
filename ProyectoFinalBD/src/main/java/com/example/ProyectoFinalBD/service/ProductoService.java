package com.example.ProyectoFinalBD.service;

import com.example.ProyectoFinalBD.entity.Producto;
import java.util.List;
import java.util.Optional;

public interface ProductoService {
    List<Producto> listar();
    Optional<Producto> obtenerPorId(Long id);
    Producto guardar(Producto producto);
    Producto editar(Long id, Producto producto);
    void eliminar(Long id);
}