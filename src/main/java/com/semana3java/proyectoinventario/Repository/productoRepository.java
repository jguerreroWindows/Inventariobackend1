package com.semana3java.proyectoinventario.Repository;

import com.semana3java.proyectoinventario.Entity.productoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface productoRepository extends JpaRepository<productoEntity,Integer> {
}
