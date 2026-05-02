package com.sebastiansantiago.sistemaventas.repository;

import com.sebastiansantiago.sistemaventas.entity.Productos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductosRepository extends JpaRepository<Productos, Integer> {
}
