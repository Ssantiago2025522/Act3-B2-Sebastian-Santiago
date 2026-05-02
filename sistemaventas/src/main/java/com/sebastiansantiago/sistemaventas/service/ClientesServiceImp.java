package com.sebastiansantiago.sistemaventas.service;

import com.sebastiansantiago.sistemaventas.entity.Clientes;
import com.sebastiansantiago.sistemaventas.exception.ResourceNotFoundException;
import com.sebastiansantiago.sistemaventas.repository.ClientesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientesServiceImp implements ClientesService{
    private final ClientesRepository clientesRepository;

    public ClientesServiceImp(ClientesRepository clientesRepository) {
        this.clientesRepository = clientesRepository;
    }

    @Override
    public List<Clientes> listar() {
        return clientesRepository.findAll();
    }

    @Override
    public Clientes crear(Clientes clientes) {
        clientes.setEstado(1);
        return clientesRepository.save(clientes);
    }

    @Override
    public Clientes actualizar(Clientes clientes, Integer dpi) {
        Clientes existe = buscarPorId(dpi);

        existe.setDpiCliente(clientes.getDpiCliente());
        existe.setNombreCliente(clientes.getNombreCliente());
        existe.setApellidoCliente(clientes.getApellidoCliente());
        existe.setDireccion(clientes.getDireccion());
        existe.setEstado(clientes.getEstado());
        return clientesRepository.save(existe);
    }

    @Override
    public Clientes buscarPorId(Integer dpi) {
        return clientesRepository.findById(dpi).orElseThrow(() -> new ResourceNotFoundException("No se encontro al cliente con dpi: "+ dpi));
    }

    @Override
    public void eliminar(Integer dpi) {
        if(!clientesRepository.existsById(dpi)){
            throw new ResourceNotFoundException("Cliente no encontrado con dpi: " + dpi);
        }
        clientesRepository.deleteById(dpi);
    }
}