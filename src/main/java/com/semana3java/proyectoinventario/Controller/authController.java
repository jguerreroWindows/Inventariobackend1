package com.semana3java.proyectoinventario.Controller;

import com.semana3java.proyectoinventario.Dtos.authRequest;
import com.semana3java.proyectoinventario.Dtos.authResponse;
import com.semana3java.proyectoinventario.Service.authService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class authController {

    @Autowired
    private authService authService;

    @PostMapping("/login")
    public ResponseEntity<authResponse> login(@RequestBody authRequest request) {

        authResponse response = authService.login(request);

        return ResponseEntity.ok(response);
    }
}