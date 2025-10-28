package com.example.ProyectoFinalBD.service;

import com.example.ProyectoFinalBD.entity.DetalleVenta;
import java.util.List;
import java.util.Optional;

public interface DetalleVentaService {
    List<DetalleVenta> listar();
    Optional<DetalleVenta> obtenerPorId(Long id);
    DetalleVenta guardar(DetalleVenta detalleVenta);
    void eliminar(Long id);
}