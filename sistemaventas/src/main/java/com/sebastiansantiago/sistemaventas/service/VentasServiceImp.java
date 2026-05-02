package com.sebastiansantiago.sistemaventas.service;

import com.sebastiansantiago.sistemaventas.entity.Ventas;
import com.sebastiansantiago.sistemaventas.exception.ResourceNotFoundException;
import com.sebastiansantiago.sistemaventas.repository.VentasRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VentasServiceImp implements VentasService{
    private final VentasRepository ventasRepository;

    public VentasServiceImp(VentasRepository ventasRepository) {
        this.ventasRepository = ventasRepository;
    }

    @Override
    public List<Ventas> listar() {
        return ventasRepository.findAll();
    }

    @Override
    public Ventas crear(Ventas ventas) {
        ventas.setCodigoVenta(null);
        return ventasRepository.save(ventas);
    }

    @Override
    public Ventas actualizar(Ventas ventas, Integer codigoVenta) {
        Ventas existe = buscarPorId(codigoVenta);

        existe.setFechaVenta(ventas.getFechaVenta());
        existe.setTotal(ventas.getTotal());
        existe.setEstado(ventas.getEstado());
        existe.setClientes(ventas.getClientes());
        existe.setUsuarios(ventas.getUsuarios());

        return ventasRepository.save(existe);
    }

    @Override
    public Ventas buscarPorId(Integer codigoVenta) {
        return ventasRepository.findById(codigoVenta).orElseThrow(() -> new ResourceNotFoundException("Venta no encontrada con codigo: " + codigoVenta));
    }

    @Override
    public void eliminar(Integer codigoVenta) {
        if(!ventasRepository.existsById(codigoVenta)){
            throw new ResourceNotFoundException("Venta no encontrada con codigo: "+ codigoVenta);
        }
        ventasRepository.deleteById(codigoVenta);
    }
}