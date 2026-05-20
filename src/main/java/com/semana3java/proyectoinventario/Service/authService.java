package com.semana3java.proyectoinventario.Service;

import com.semana3java.proyectoinventario.Dtos.authRequest;
import com.semana3java.proyectoinventario.Dtos.authResponse;

public interface authService {

    authResponse login(authRequest request);

}
