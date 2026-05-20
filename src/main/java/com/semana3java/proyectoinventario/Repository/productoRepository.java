package com.semana3java.proyectoinventario.Repository;

import com.semana3java.proyectoinventario.Entity.productoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;

public interface productoRepository extends JpaRepository<productoEntity,Integer> {

    Page<productoEntity> findByNombreProductoContainingIgnoreCase(String nombreProducto, Pageable pageable);
}
