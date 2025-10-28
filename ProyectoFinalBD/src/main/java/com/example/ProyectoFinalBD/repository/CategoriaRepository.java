package com.example.ProyectoFinalBD.repository;

import com.example.ProyectoFinalBD.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}