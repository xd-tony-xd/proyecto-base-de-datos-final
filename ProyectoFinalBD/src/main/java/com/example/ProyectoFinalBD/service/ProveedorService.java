package com.example.ProyectoFinalBD.service;

import com.example.ProyectoFinalBD.entity.Proveedor;
import java.util.List;
import java.util.Optional;

public interface ProveedorService {
    List<Proveedor> listar();
    Optional<Proveedor> obtenerPorId(Long id);
    Proveedor guardar(Proveedor proveedor);
    Proveedor editar(Long id, Proveedor proveedor);
    void eliminar(Long id);
}