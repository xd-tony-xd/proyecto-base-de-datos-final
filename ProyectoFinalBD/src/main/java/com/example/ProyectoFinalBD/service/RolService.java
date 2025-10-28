package com.example.ProyectoFinalBD.service;

import com.example.ProyectoFinalBD.entity.Rol;
import java.util.List;
import java.util.Optional;

public interface RolService {
    List<Rol> listar();
    Optional<Rol> obtenerPorId(Long id);
    Rol guardar(Rol rol);
    Rol editar(Long id, Rol rol);
    void eliminar(Long id);
}