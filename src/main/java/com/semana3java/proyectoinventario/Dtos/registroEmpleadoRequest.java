package com.semana3java.proyectoinventario.Dtos;

import lombok.Data;

import java.util.Date;

@Data
public class registroEmpleadoRequest {

    private String username;
    private String password;
    private String correo;
    private Date fechadeNacimiento;

}
