package com.sebastiansantiago.sistemaventas.service;

import com.sebastiansantiago.sistemaventas.entity.Clientes;

import java.util.List;

public interface ClientesService {
    List<Clientes> listar();
    Clientes crear(Clientes clientes);
    Clientes actualizar(Clientes clientes, Integer dpi);
    Clientes buscarPorId(Integer dpi);
    void eliminar(Integer dpi);
}
