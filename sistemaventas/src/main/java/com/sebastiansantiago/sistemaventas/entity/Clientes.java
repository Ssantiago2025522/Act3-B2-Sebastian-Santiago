package com.sebastiansantiago.sistemaventas.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Clientes")
public class Clientes {

    @Id
    @NotNull(message = "El dpi no puede ir vacio")
    @Column(name = "dpi_cliente")
    private Integer dpiCliente;

    @NotBlank(message = "El nombre no puede estar vacio")
    @Column(name = "nombre_cliente")
    @Size(min = 4, max = 50, message = "El nombre no puede ser menor a 4 caracteres ni superar de 50")
    private String nombreCliente;

    @NotBlank(message = "El apellido no puede estar vacio")
    @Column(name = "apellido_cliente")
    @Size(min = 3, max = 50, message = "El apellido no puede ser menor a 3 caracteres ni superar los 50")
    private String apellidoCliente;

    @NotBlank(message = "La direccion no puede estar vacia")
    @Column(name = "direccion")
    @Size(min = 4, max = 100, message = "La direccio no puede ser menor a 4 caracteres ni superar los 100")
    private String direccion;

    @Column(name = "estado")
    private Integer estado;
}
