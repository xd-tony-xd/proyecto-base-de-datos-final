package com.example.ProyectoFinalBD.service.impl;

import com.example.ProyectoFinalBD.entity.Proveedor;
import com.example.ProyectoFinalBD.repository.ProveedorRepository;
import com.example.ProyectoFinalBD.service.ProveedorService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public ProveedorServiceImpl(ProveedorRepository proveedorRepository) {
        this.proveedorRepository = proveedorRepository;
    }

    @Override
    public List<Proveedor> listar() {
        return proveedorRepository.findAll();
    }

    @Override
    public Optional<Proveedor> obtenerPorId(Long id) {
        return proveedorRepository.findById(id);
    }

    @Override
    public Proveedor guardar(Proveedor proveedor) {
        return proveedorRepository.save(proveedor);
    }

    @Override
    public Proveedor editar(Long id, Proveedor proveedorActualizado) {
        Optional<Proveedor> optional = proveedorRepository.findById(id);
        if(optional.isEmpty()) return null;

        Proveedor proveedor = optional.get();
        proveedor.setRazonSocial(proveedorActualizado.getRazonSocial());
        proveedor.setContacto(proveedorActualizado.getContacto());
        proveedor.setTelefono(proveedorActualizado.getTelefono());
        proveedor.setDireccion(proveedorActualizado.getDireccion());
        proveedor.setEstado(proveedorActualizado.getEstado());
        return proveedorRepository.save(proveedor);
    }

    @Override
    public void eliminar(Long id) {
        proveedorRepository.deleteById(id);
    }
}
