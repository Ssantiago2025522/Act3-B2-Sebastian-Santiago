package com.sebastiansantiago.sistemaventas.security;

import com.sebastiansantiago.sistemaventas.entity.Usuarios;
import com.sebastiansantiago.sistemaventas.service.UsuariosService;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuariosService usuariosService;

    public UsuarioDetailsService(UsuariosService usuariosService) {
        this.usuariosService = usuariosService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Usuarios usuario = usuariosService.buscarPorUsername(username);

        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario no encontrado");
        }

        // ← AÑADIR ESTOS LOGS TEMPORALES
        System.out.println("=== DEBUG LOGIN ===");
        System.out.println("Username: " + usuario.getUsername());
        System.out.println("Password hash: " + usuario.getPassword());
        System.out.println("Rol: " + usuario.getRol());
        System.out.println("Estado: " + usuario.getEstado());
        System.out.println("===================");

        return new UsuarioDetails(usuario);
    }
}
