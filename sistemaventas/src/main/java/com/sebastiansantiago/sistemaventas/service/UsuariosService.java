package com.sebastiansantiago.sistemaventas.service;

import com.sebastiansantiago.sistemaventas.entity.Usuarios;

import java.util.List;

public interface UsuariosService {
    List<Usuarios> listar();
    Usuarios crear(Usuarios usuarios);
    Usuarios actualizar(Usuarios usuarios, Integer codigoUsuario);
    Usuarios buscarPorId(Integer codigoUsuario);
    void eliminar(Integer codigoUsuario);
    Usuarios buscarPorUsername(String username);
    boolean existePorUsername(String username);
}