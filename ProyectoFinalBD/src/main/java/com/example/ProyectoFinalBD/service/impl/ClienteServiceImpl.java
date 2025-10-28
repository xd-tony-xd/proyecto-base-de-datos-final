package com.example.ProyectoFinalBD.service.impl;

import com.example.ProyectoFinalBD.entity.Cliente;
import com.example.ProyectoFinalBD.repository.ClienteRepository;
import com.example.ProyectoFinalBD.service.ClienteService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    @Override
    public Optional<Cliente> obtenerPorId(Long id) {
        return clienteRepository.findById(id);
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente editar(Long id, Cliente clienteActualizado) {
        Optional<Cliente> optional = clienteRepository.findById(id);
        if(optional.isEmpty()) return null;

        Cliente cliente = optional.get();
        cliente.setDocumento(clienteActualizado.getDocumento());
        cliente.setNombres(clienteActualizado.getNombres());
        cliente.setDireccion(clienteActualizado.getDireccion());
        cliente.setTelefono(clienteActualizado.getTelefono());
        cliente.setEstado(clienteActualizado.getEstado());
        return clienteRepository.save(cliente);
    }

    @Override
    public void eliminar(Long id) {
        clienteRepository.deleteById(id);
    }
}
