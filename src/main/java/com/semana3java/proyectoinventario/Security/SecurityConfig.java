package com.semana3java.proyectoinventario.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.http.HttpMethod;

@Configuration
public class SecurityConfig {

    @Autowired
    private jwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authorizeHttpRequests(auth -> auth
                                .requestMatchers(HttpMethod.POST, "/auth/login").permitAll()
// PRODUCTOS - ADMIN y EMPLEADO pueden listar y buscar
                                .requestMatchers("/producto/listaproducto").hasAnyRole("ADMIN", "EMPLEADO")
                                .requestMatchers("/producto/buscarproducto/**").hasAnyRole("ADMIN", "EMPLEADO")
                                .requestMatchers("/producto/buscarpornombre").hasAnyRole("ADMIN", "EMPLEADO")

// PRODUCTOS - solo EMPLEADO puede registrar, editar y eliminar productos
                                .requestMatchers("/producto/registraproducto").hasRole("EMPLEADO")
                                .requestMatchers("/producto/editarproducto/**").hasRole("EMPLEADO")
                                .requestMatchers("/producto/eliminarproducto/**").hasRole("EMPLEADO")

// CATEGORÍAS - solo ADMIN puede manejar categorías
                                .requestMatchers("/categoria/**").hasRole("ADMIN")

// USUARIOS - solo ADMIN crea usuarios empleados
                                .requestMatchers("/usuarios/**").hasRole("ADMIN")

                                .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config
    ) throws Exception {
        return config.getAuthenticationManager();
    }
}