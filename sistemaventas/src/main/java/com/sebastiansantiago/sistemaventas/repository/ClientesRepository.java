package com.sebastiansantiago.sistemaventas.repository;

import com.sebastiansantiago.sistemaventas.entity.Clientes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientesRepository extends JpaRepository<Clientes, Integer> {
}
