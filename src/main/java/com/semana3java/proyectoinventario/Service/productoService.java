package com.semana3java.proyectoinventario.Service;

import com.semana3java.proyectoinventario.Entity.productoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface productoService {

    List<productoEntity> listaProductos();

    productoEntity insertarActualizarProducto(productoEntity pro);

    void eliminaProducto(int codigoProducto);

    Optional<productoEntity> buscaproducto(int codigoProducto);

    Page<productoEntity> listaProductosPaginado(Pageable pageable);

    Page<productoEntity> buscarProductoPorNombre(String nombreProducto, Pageable pageable);

}
