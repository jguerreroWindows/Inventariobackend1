package com.semana3java.proyectoinventario.Repository;


import com.semana3java.proyectoinventario.Entity.usuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface usuarioRepository  extends JpaRepository<usuarioEntity,Integer> {

    Optional<usuarioEntity> findByUsername(String username);

    Optional<usuarioEntity> findByCorreo(String correo);

    boolean existsByUsername(String username);

    boolean existsByCorreo(String correo);

}
