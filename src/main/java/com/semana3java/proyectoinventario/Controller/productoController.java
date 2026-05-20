package com.semana3java.proyectoinventario.Controller;

import com.semana3java.proyectoinventario.Entity.productoEntity;
import com.semana3java.proyectoinventario.Service.productoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Optional;

@RestController
@RequestMapping("/producto")
public class productoController {

    @Autowired
    private productoService productoService;

    @GetMapping("/listaproducto")
    public ResponseEntity<Page<productoEntity>> listaProducto(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<productoEntity> productos =
                productoService.listaProductosPaginado(pageable);
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/buscarproducto/{codigoProducto}")
    public ResponseEntity<?> buscarProducto(@PathVariable int codigoProducto) {
        Optional<productoEntity> producto =
                productoService.buscaproducto(codigoProducto);
        if (producto.isPresent()) {
            return ResponseEntity.ok(producto.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/buscarpornombre")
    public ResponseEntity<Page<productoEntity>> buscarProductoPorNombre(@RequestParam String nombre, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size){
        Pageable pageable = PageRequest.of(page, size);
        Page<productoEntity> productos = productoService.buscarProductoPorNombre(nombre, pageable);
        return ResponseEntity.ok(productos);
    }


    @PostMapping("/registraproducto")
    public ResponseEntity<String> registraProducto(@RequestBody productoEntity producto) {
        productoEntity nuevoProducto = productoService.insertarActualizarProducto(producto);
        return ResponseEntity.ok("Se agregó el producto: " + nuevoProducto.getNombreProducto());
    }
    @PutMapping("/editarproducto/{codigoProducto}")
    public ResponseEntity<String> editarProducto(@PathVariable int codigoProducto, @RequestBody productoEntity producto) {
        producto.setCodigoProducto(codigoProducto);
        productoEntity productoActualizado =
                productoService.insertarActualizarProducto(producto);
        return ResponseEntity.ok("Se actualizo el producto: " + productoActualizado.getNombreProducto());
    }

    @DeleteMapping("/eliminarproducto/{codigoProducto}")
    public ResponseEntity<String> eliminarProducto(@PathVariable int codigoProducto) {

        Optional<productoEntity> producto =
                productoService.buscaproducto(codigoProducto);
        if (producto.isPresent()) {
            String nombre = producto.get().getNombreProducto();
            productoService.eliminaProducto(codigoProducto);
            return ResponseEntity.ok("Se eliminó el producto: " + nombre);
        }
        return ResponseEntity.ok("El producto no existe");
    }

}
