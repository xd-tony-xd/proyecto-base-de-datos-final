package com.example.ProyectoFinalBD.service.impl;

import com.example.ProyectoFinalBD.entity.Categoria;
import com.example.ProyectoFinalBD.repository.CategoriaRepository;
import com.example.ProyectoFinalBD.service.CategoriaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    @Override
    public Optional<Categoria> obtenerPorId(Long id) {
        return categoriaRepository.findById(id);
    }

    @Override
    public Categoria guardar(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    @Override
    public Categoria editar(Long id, Categoria categoriaActualizada) {
        Optional<Categoria> optional = categoriaRepository.findById(id);
        if(optional.isEmpty()) return null;

        Categoria categoria = optional.get();
        categoria.setNombre(categoriaActualizada.getNombre());
        categoria.setDescripcion(categoriaActualizada.getDescripcion());
        categoria.setEstado(categoriaActualizada.getEstado());
        return categoriaRepository.save(categoria);
    }

    @Override
    public void eliminar(Long id) {
        categoriaRepository.deleteById(id);
    }
}
