package com.semana3java.proyectoinventario.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Entity
@Data
@Table(name = "tb_productos")
public class productoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int codigoProducto;

    @NotBlank(message = "El nombre del producto no puede estar vacío")
    @Pattern(
            regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$",
            message = "El nombre solo puede contener letras"
    )
    private String nombreProducto;
    @PositiveOrZero(message = "El stock no puede ser negativo")
    private int stockProducto;
    @PositiveOrZero(message = "El precio no puede ser negativo")
    private double precioProducto;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Temporal(TemporalType.DATE)
    private Date fechadeingresoProducto;

    @ManyToOne
    @JoinColumn(name="id_categoria")
    private categoriaEntity categoria;


}
