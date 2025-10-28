package com.example.ProyectoFinalBD.service;

import com.example.ProyectoFinalBD.entity.Cliente;
import java.util.List;
import java.util.Optional;

public interface ClienteService {
    List<Cliente> listar();
    Optional<Cliente> obtenerPorId(Long id);
    Cliente guardar(Cliente cliente);
    Cliente editar(Long id, Cliente cliente);
    void eliminar(Long id);
}