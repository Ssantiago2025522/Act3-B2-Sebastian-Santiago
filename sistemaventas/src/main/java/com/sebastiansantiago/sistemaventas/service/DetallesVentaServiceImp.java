package com.sebastiansantiago.sistemaventas.service;

import com.sebastiansantiago.sistemaventas.entity.DetallesVenta;
import com.sebastiansantiago.sistemaventas.exception.ResourceNotFoundException;
import com.sebastiansantiago.sistemaventas.repository.DetallesVentaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetallesVentaServiceImp implements DetallesVentasService{
    private final DetallesVentaRepository detallesVentaRepository;

    public DetallesVentaServiceImp(DetallesVentaRepository detallesVentaRepository) {
        this.detallesVentaRepository = detallesVentaRepository;
    }

    @Override
    public List<DetallesVenta> listar() {
        return detallesVentaRepository.findAll();
    }

    @Override
    public DetallesVenta crear(DetallesVenta detallesVenta) {
        detallesVenta.setCodigoDetalleVenta(null);
        return detallesVentaRepository.save(detallesVenta);
    }

    @Override
    public DetallesVenta actualizar(DetallesVenta detallesVenta, Integer codigoDetalleVenta) {
        DetallesVenta existe = buscarPorId(codigoDetalleVenta);

        existe.setCantidad(detallesVenta.getCantidad());
        existe.setPrecioUnitario(detallesVenta.getPrecioUnitario());
        existe.setSubtotal(detallesVenta.getSubtotal());
        existe.setProductos(detallesVenta.getProductos());
        existe.setVentas(detallesVenta.getVentas());
        return detallesVentaRepository.save(existe);
    }

    @Override
    public DetallesVenta buscarPorId(Integer codigoDetalleVenta) {
        return detallesVentaRepository.findById(codigoDetalleVenta).orElseThrow(() -> new ResourceNotFoundException("El detalle de la venta no se encontro: " + codigoDetalleVenta));
    }

    @Override
    public void eliminar(Integer codigoDetalleVenta) {
        if(!detallesVentaRepository.existsById(codigoDetalleVenta)){
            throw new ResourceNotFoundException("Detalle de venta no encontrado con codigo: "+ codigoDetalleVenta);
        }
        detallesVentaRepository.deleteById(codigoDetalleVenta);
    }
}
