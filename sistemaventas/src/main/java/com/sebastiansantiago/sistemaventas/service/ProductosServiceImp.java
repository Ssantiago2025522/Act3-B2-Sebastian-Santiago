package com.sebastiansantiago.sistemaventas.service;


import com.sebastiansantiago.sistemaventas.entity.Productos;
import com.sebastiansantiago.sistemaventas.exception.ResourceNotFoundException;
import com.sebastiansantiago.sistemaventas.repository.ProductosRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductosServiceImp implements ProductosService{
    private final ProductosRepository productosRepository;

    public ProductosServiceImp(ProductosRepository productosRepository) {
        this.productosRepository = productosRepository;
    }

    @Override
    public List<Productos> listar() {
        return productosRepository.findAll();
    }

    @Override
    public Productos crear(Productos productos) {
        productos.setCodigoProducto(null);
        return productosRepository.save(productos);
    }

    @Override
    public Productos actualizar(Productos productos, Integer codigoProducto) {
        Productos existe = buscarPorId(codigoProducto);

        existe.setNombreProducto(productos.getNombreProducto());
        existe.setPrecio(productos.getPrecio());
        existe.setStock(productos.getStock());
        existe.setEstado(productos.getEstado());
        return productosRepository.save(existe);
    }

    @Override
    public Productos buscarPorId(Integer codigoProducto) {
        return productosRepository.findById(codigoProducto).orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con codigo: "+ codigoProducto));
    }

    @Override
    public void eliminar(Integer codigoProducto) {
        if(!productosRepository.existsById(codigoProducto)){
            throw new ResourceNotFoundException("Producto no encontrado con codigo: " + codigoProducto);
        }
        productosRepository.deleteById(codigoProducto);
    }
}