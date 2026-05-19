package com.semana3java.proyectoinventario.Service;

import com.semana3java.proyectoinventario.Entity.categoriaEntity;
import com.semana3java.proyectoinventario.Repository.categoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class categoriaServiceImpl implements categoriaService {

    @Autowired
    private categoriaRepository categoriaRepository;


    @Override
    public List<categoriaEntity> listaCategorias() {
        return categoriaRepository.findAll();
    }

    @Override
    public categoriaEntity insertarActualizarCategorias(categoriaEntity cate) {
        return categoriaRepository.save(cate);
    }

    @Override
    public void eliminaCategorias(int idCategoria) {
      categoriaRepository.deleteById(idCategoria);
    }

    @Override
    public Optional<categoriaEntity> buscaCategorias(int idCategoria) {
        return categoriaRepository.findById(idCategoria);
    }
}
