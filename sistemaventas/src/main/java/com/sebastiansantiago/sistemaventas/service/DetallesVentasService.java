package com.sebastiansantiago.sistemaventas.service;

import com.sebastiansantiago.sistemaventas.entity.DetallesVenta;

import java.util.List;

public interface DetallesVentasService {
    List<DetallesVenta> listar();
    DetallesVenta crear(DetallesVenta detallesVenta);
    DetallesVenta actualizar(DetallesVenta detallesVenta, Integer codigoDetalleVenta);
    DetallesVenta buscarPorId(Integer codigoDetalleVenta);
    void eliminar(Integer codigoDetalleVenta);
}
