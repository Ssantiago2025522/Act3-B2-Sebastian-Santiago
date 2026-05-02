package com.sebastiansantiago.sistemaventas.repository;

import com.sebastiansantiago.sistemaventas.entity.Ventas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentasRepository extends JpaRepository<Ventas, Integer> {
}
