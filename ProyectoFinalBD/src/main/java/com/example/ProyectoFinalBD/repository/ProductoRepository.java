package com.example.ProyectoFinalBD.repository;

import com.example.ProyectoFinalBD.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}