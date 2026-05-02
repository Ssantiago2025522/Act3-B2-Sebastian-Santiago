package com.sebastiansantiago.sistemaventas.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Usuarios")
public class Usuarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_usuario")
    private Integer codigoUsuario;

    @NotBlank(message = "El username no puede estar vacio")
    @Size(min = 2, max = 255, message = "El username no puede ser menor a 2 caracteres ni superar los 45")
    @Column(unique = true, nullable = false, name = "username")
    private String username;

    @NotBlank(message = "La contraseña no puede estar vacia")
    @Size(min = 8, max = 255, message = "El password debe tener entre 8 y 45 caracteres")
    @Column(name = "password")
    private String password;

    @Email
    @NotBlank(message = "El correo no puede estar vacio")
    @Column(unique = true, nullable = false, name = "email")
    private String email;


    @Size(min = 2, max = 45, message = "El email no puede ser menor a 2 caracteres ni superar los 45")
    @Column(name = "rol")

    private String rol;

    @Column(name = "estado")
    private Integer estado;
}

