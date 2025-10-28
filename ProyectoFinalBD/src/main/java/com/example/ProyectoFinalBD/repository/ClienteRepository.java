package com.example.ProyectoFinalBD.repository;

import com.example.ProyectoFinalBD.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}