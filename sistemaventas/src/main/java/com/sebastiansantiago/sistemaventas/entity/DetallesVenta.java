package com.sebastiansantiago.sistemaventas.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "DetallesVenta")
public class DetallesVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_detalle_venta")
    private Integer codigoDetalleVenta;

    @NotNull(message = "La cantidad no puede estar vacia")
    @Column(name = "cantidad")
    @Min(value = 1, message = "La cantidad no puede ser negativa")
    private Integer cantidad;

    @NotNull(message = "El precio unitario no puede estar vacio")
    @Column(name = "precio_unitario")
    @DecimalMin(value = "0.1", message = "EL precio unitario no puede ser negativo")
    private Double precioUnitario;

    @NotNull(message = "El subtotal no puede estar vacio")
    @Column(name = "subtotal")
    @DecimalMin(value = "0.1", message = "El subtotal no puede ser negativo")
    private Double subtotal;

    @ManyToOne
    @JoinColumn(name = "productos_codigo_producto", referencedColumnName = "codigo_producto", foreignKey = @ForeignKey(name = "fk_codigo_producto"))
    @NotNull(message = "El codigo del producto no puede estar vacio")
    private Productos productos;

    @ManyToOne
    @JoinColumn(name = "ventas_codigo_venta", referencedColumnName = "codigo_venta", foreignKey = @ForeignKey(name = "fk_codigo_venta"))
    @NotNull(message = "El codigo de venta no puede estar vacio")
    private Ventas ventas;
}
