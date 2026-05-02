package com.sebastiansantiago.sistemaventas.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Productos")
public class Productos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_producto")
    private Integer codigoProducto;

    @NotBlank(message = "El nombre del producto no puede estar vacio")
    @Column(name = "nombre_producto")
    @Size(min = 2, max = 60, message = "El nombre no puede ser menor a 2 caracteres ni superar los 60")
    private String nombreProducto;

    @NotNull(message = "El precio no puede estar vacio")
    @Column(name = "precio")
    @DecimalMin(value = "0.1", message = "El precio no puede ser negativo")
    private Double precio;

    @NotNull(message = "El stock no puede estar vacio")
    @Column(name = "stock")
    @Min(value = 1, message = "El stock no puede ser negativo")
    private Integer stock;

    @Column(name = "estado")
    private Integer estado;
}
