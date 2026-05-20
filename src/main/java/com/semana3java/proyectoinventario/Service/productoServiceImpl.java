package com.semana3java.proyectoinventario.Service;

import com.semana3java.proyectoinventario.Entity.productoEntity;
import com.semana3java.proyectoinventario.Repository.productoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class productoServiceImpl implements productoService{

    @Autowired
    private productoRepository productoRepository;

    @Override
    public List<productoEntity> listaProductos() {
        return productoRepository.findAll();
    }

    @Override
    public productoEntity insertarActualizarProducto(productoEntity pro) {
        return productoRepository.save(pro);
    }

    @Override
    public void eliminaProducto(int codigoProducto) {
        productoRepository.deleteById(codigoProducto);
    }

    @Override
    public Optional<productoEntity> buscaproducto(int codigoProducto) {
        return productoRepository.findById(codigoProducto);
    }

    @Override
    public Page<productoEntity> listaProductosPaginado(Pageable pageable) {
        return productoRepository.findAll(pageable);
    }

    @Override
    public Page<productoEntity> buscarProductoPorNombre(String nombreProducto, Pageable pageable) {
        return productoRepository.findByNombreProductoContainingIgnoreCase(nombreProducto, pageable);
    }
}
