package com.example.ProyectoFinalBD.service.impl;

import com.example.ProyectoFinalBD.entity.Venta;
import com.example.ProyectoFinalBD.repository.VentaRepository;
import com.example.ProyectoFinalBD.service.VentaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;

    public VentaServiceImpl(VentaRepository ventaRepository) {
        this.ventaRepository = ventaRepository;
    }

    @Override
    public List<Venta> listar() {
        return ventaRepository.findAll();
    }

    @Override
    public Optional<Venta> obtenerPorId(Long id) {
        return ventaRepository.findById(id);
    }

    @Override
    public Venta guardar(Venta venta) {
        return ventaRepository.save(venta);
    }

    @Override
    public void eliminar(Long id) {
        ventaRepository.deleteById(id);
    }
}
