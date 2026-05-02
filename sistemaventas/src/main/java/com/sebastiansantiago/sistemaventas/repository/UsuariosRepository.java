package com.sebastiansantiago.sistemaventas.repository;

import com.sebastiansantiago.sistemaventas.entity.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuariosRepository extends JpaRepository<Usuarios, Integer> {

    Usuarios findByUsername(String username);
    boolean existsByUsername(String username);
}
