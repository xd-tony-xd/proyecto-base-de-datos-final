    package com.example.ProyectoFinalBD.service;

    import com.example.ProyectoFinalBD.entity.Venta;
    import java.util.List;
    import java.util.Optional;

    public interface VentaService {
        List<Venta> listar();
        Optional<Venta> obtenerPorId(Long id);
        Venta guardar(Venta venta);
        void eliminar(Long id);
    }