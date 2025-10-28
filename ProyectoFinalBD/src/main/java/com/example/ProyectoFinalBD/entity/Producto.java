package com.example.ProyectoFinalBD.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private Long id;

    private String nombre;
    private String descripcion;
    private String imagen;
    private BigDecimal precioCompra;
    private BigDecimal precioVenta;
    private Integer stock;
    private Boolean estado;

    @ManyToOne
    @JoinColumn(name = "id_categoria")
    private Categoria categoria;
}
