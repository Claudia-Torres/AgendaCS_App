package com.sena.agendacs_app.controller;

import com.sena.agendacs_app.model.Servicio;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

// IMPORTANTE: Cambiamos 'class' por 'interface'
public interface ServicioApi {

    /**
     * Punto 10 y 19: Codificación del módulo de conexión.
     * Este método enviará un objeto Servicio al servidor mediante una petición POST.
     * La ruta final será: http://10.0.2.2:8080/agendacs/api/servicios/registrar
     */
    @POST("servicios/registrar")
    Call<Void> guardarServicio(@Body Servicio servicio);

}