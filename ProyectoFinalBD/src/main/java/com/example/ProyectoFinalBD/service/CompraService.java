package com.example.ProyectoFinalBD.service;

import com.example.ProyectoFinalBD.entity.Compra;
import java.util.List;
import java.util.Optional;

public interface CompraService {
    List<Compra> listar();
    Optional<Compra> obtenerPorId(Long id);
    Compra guardar(Compra compra);
    void eliminar(Long id);
}