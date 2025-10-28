package com.example.ProyectoFinalBD.service.impl;

import com.example.ProyectoFinalBD.entity.Compra;
import com.example.ProyectoFinalBD.repository.CompraRepository;
import com.example.ProyectoFinalBD.service.CompraService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompraServiceImpl implements CompraService {

    private final CompraRepository compraRepository;

    public CompraServiceImpl(CompraRepository compraRepository) {
        this.compraRepository = compraRepository;
    }

    @Override
    public List<Compra> listar() {
        return compraRepository.findAll();
    }

    @Override
    public Optional<Compra> obtenerPorId(Long id) {
        return compraRepository.findById(id);
    }

    @Override
    public Compra guardar(Compra compra) {
        return compraRepository.save(compra);
    }

    @Override
    public void eliminar(Long id) {
        compraRepository.deleteById(id);
    }
}
