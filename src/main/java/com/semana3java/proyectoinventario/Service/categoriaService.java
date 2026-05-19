package com.semana3java.proyectoinventario.Service;


import com.semana3java.proyectoinventario.Entity.categoriaEntity;

import java.util.List;
import java.util.Optional;

public interface categoriaService {

    List<categoriaEntity> listaCategorias();

    categoriaEntity insertarActualizarCategorias(categoriaEntity cate);

    void eliminaCategorias(int idCategoria);

    Optional<categoriaEntity> buscaCategorias(int idCategoria);



}
