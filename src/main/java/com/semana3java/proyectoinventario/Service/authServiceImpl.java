package com.semana3java.proyectoinventario.Service;

import com.semana3java.proyectoinventario.Dtos.authRequest;
import com.semana3java.proyectoinventario.Dtos.authResponse;
import com.semana3java.proyectoinventario.Security.customUserDetailsService;
import com.semana3java.proyectoinventario.Security.jwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class authServiceImpl implements authService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private customUserDetailsService customUserDetailsService;

    @Autowired
    private jwtService jwtService;

    @Override
    public authResponse login(authRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        UserDetails userDetails =
                customUserDetailsService.loadUserByUsername(request.getUsername());
        String token = jwtService.generarToken(userDetails);
        return new authResponse(token);
    }
}