package com.sebastiansantiago.sistemaventas.service;

import com.sebastiansantiago.sistemaventas.entity.Usuarios;
import com.sebastiansantiago.sistemaventas.exception.ResourceNotFoundException;
import com.sebastiansantiago.sistemaventas.repository.UsuariosRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuariosServiceImp implements UsuariosService{
    private final UsuariosRepository usuariosRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuariosServiceImp(UsuariosRepository usuariosRepository, PasswordEncoder passwordEncoder) {
        this.usuariosRepository = usuariosRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<Usuarios> listar() {
        return usuariosRepository.findAll();
    }

    @Override
    public Usuarios crear(Usuarios usuarios) {
        usuarios.setCodigoUsuario(null);
        return usuariosRepository.save(usuarios);
    }

    @Override
    public Usuarios actualizar(Usuarios usuarios, Integer codigoUsuario) {
        Usuarios existe = buscarPorId(codigoUsuario);

        existe.setUsername(usuarios.getUsername());
        existe.setPassword(passwordEncoder.encode(usuarios.getPassword())); // ← encriptar
        existe.setEmail(usuarios.getEmail());
        existe.setRol(usuarios.getRol());
        existe.setEstado(usuarios.getEstado());
        return usuariosRepository.save(existe);
    }

    @Override
    public Usuarios buscarPorId(Integer codigoUsuario) {
        return usuariosRepository.findById(codigoUsuario).orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con codigo: " + codigoUsuario));
    }

    @Override
    public Usuarios buscarPorUsername(String username) {
        return usuariosRepository.findByUsername(username);
    }

    @Override
    public boolean existePorUsername(String username) {
        return usuariosRepository.existsByUsername(username);
    }

    @Override
    public void eliminar(Integer codigoUsuario) {
        if(!usuariosRepository.existsById(codigoUsuario)){
            throw new ResourceNotFoundException("Usuario no encontrado con codigo: "+ codigoUsuario);
        }
        usuariosRepository.deleteById(codigoUsuario);
    }



}