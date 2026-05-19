package com.semana3java.proyectoinventario.Controller;

import com.semana3java.proyectoinventario.Entity.categoriaEntity;
import com.semana3java.proyectoinventario.Service.categoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tipocategoria")
public class categoriaController {

    @Autowired
    private categoriaService categoriaService;

    @GetMapping("/listacategoria")
    public ResponseEntity<List<categoriaEntity>> listacategoria(){
        List<categoriaEntity> listacategoria = categoriaService.listaCategorias();
        return ResponseEntity.ok(listacategoria);
    }
    @PostMapping("/registracategoria")
    public ResponseEntity<String> registraCategoria(@RequestBody categoriaEntity categoria) {
        categoriaEntity nuevaCategoria = categoriaService.insertarActualizarCategorias(categoria);
        return ResponseEntity.ok(
                "Se agregó la nueva categoría: " + nuevaCategoria.getNombreCategoria()
        );
    }

    @PutMapping("/editarcategoria/{idCategoria}")
    public ResponseEntity<String> editarCategoria(@PathVariable int idCategoria, @RequestBody categoriaEntity categoria) {
        categoria.setIdCategoria(idCategoria);
        categoriaEntity categoriaActualizada = categoriaService.insertarActualizarCategorias(categoria);
        return ResponseEntity.ok("Se editó la categoría: " + categoriaActualizada.getNombreCategoria());
    }

    @DeleteMapping("/eliminarcategoria/{idCategoria}")
    public ResponseEntity<String> eliminarCategoria(@PathVariable int idCategoria) {
        Optional<categoriaEntity> categoria = categoriaService.buscaCategorias(idCategoria);
        if (categoria.isPresent()) {
            String nombre = categoria.get().getNombreCategoria();
            categoriaService.eliminaCategorias(idCategoria);
            return ResponseEntity.ok(
                    "Se eliminó la categoría: " + nombre
            );
        }
        return ResponseEntity.ok("La categoría no existe");
    }
}
