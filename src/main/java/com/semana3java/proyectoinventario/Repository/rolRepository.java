package com.semana3java.proyectoinventario.Repository;

import com.semana3java.proyectoinventario.Entity.rolEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface rolRepository extends JpaRepository<rolEntity,Integer> {

    Optional<rolEntity> findByNombre(String nombre);

}
