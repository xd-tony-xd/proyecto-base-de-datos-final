package com.example.ProyectoFinalBD.service.impl;

import com.example.ProyectoFinalBD.entity.Rol;
import com.example.ProyectoFinalBD.repository.RolRepository;
import com.example.ProyectoFinalBD.service.RolService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RolServiceImpl implements RolService {

    private final RolRepository rolRepository;

    public RolServiceImpl(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @Override
    public List<Rol> listar() {
        return rolRepository.findAll();
    }

    @Override
    public Optional<Rol> obtenerPorId(Long id) {
        return rolRepository.findById(id);
    }

    @Override
    public Rol guardar(Rol rol) {
        return rolRepository.save(rol);
    }

    @Override
    public Rol editar(Long id, Rol rolActualizado) {
        Optional<Rol> optional = rolRepository.findById(id);
        if(optional.isEmpty()) return null;

        Rol rol = optional.get();
        rol.setNombre(rolActualizado.getNombre());
        rol.setDescripcion(rolActualizado.getDescripcion());
        return rolRepository.save(rol);
    }

    @Override
    public void eliminar(Long id) {
        rolRepository.deleteById(id);
    }
}
