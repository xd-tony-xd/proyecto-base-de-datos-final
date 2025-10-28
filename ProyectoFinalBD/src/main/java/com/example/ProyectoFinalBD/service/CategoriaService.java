package com.example.ProyectoFinalBD.service;

import com.example.ProyectoFinalBD.entity.Categoria;
import java.util.List;
import java.util.Optional;

public interface CategoriaService {
    List<Categoria> listar();
    Optional<Categoria> obtenerPorId(Long id);
    Categoria guardar(Categoria categoria);
    Categoria editar(Long id, Categoria categoria);
    void eliminar(Long id);
}