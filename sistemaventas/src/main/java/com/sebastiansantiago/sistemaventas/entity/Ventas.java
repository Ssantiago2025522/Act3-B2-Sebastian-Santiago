package com.sebastiansantiago.sistemaventas.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Ventas")
public class Ventas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_venta")
    private Integer codigoVenta;

    @NotBlank(message = "La fecha no puede estar vacia")
    @Column(name = "fecha_venta")
    @Size(min = 10, max = 10, message = "La fecha se debe anotar como año-mes-dia, ejemplo: 2026-02-15")
    private String fechaVenta;

    @NotNull(message = "El total no puede estar vacio")
    @Column(name = "total")
    private Double total;

    @Column(name = "estado")
    private Integer estado;

    @ManyToOne
    @JoinColumn(name = "clientes_dpi_cliente", referencedColumnName = "dpi_cliente", foreignKey = @ForeignKey(name = "fk_ventas_clientes"))
    @NotNull(message = "El dpi del cliente no puede estar vacio")
    private Clientes clientes;

    @ManyToOne
    @JoinColumn(name = "usuarios_codigo_usuario", referencedColumnName = "codigo_usuario", foreignKey = @ForeignKey(name = "fk_ventas_usuarios"))
    @NotNull(message = "El codigo del usuario no puede estar vacio")
    private Usuarios usuarios;
}

