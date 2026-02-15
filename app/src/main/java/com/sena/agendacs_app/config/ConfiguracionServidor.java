package com.sena.agendacs_app.config;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory; // Error corregido: era punto (.), no dos puntos (:)


public class ConfiguracionServidor {

    // IP 10.0.2.2 es la dirección especial para acceder al localhost de tu PC desde el emulador
    private static final String BASE_URL = "http://10.0.2.2:8080/agendacs/api/";
    private static Retrofit retrofit = null;

    // Patrón Singleton para la configuración del servidor (Punto 17)
    public static Retrofit getCliente() {
        if (retrofit == null) {
            try {
                retrofit = new Retrofit.Builder()
                        .baseUrl(BASE_URL)
                        .addConverterFactory(GsonConverterFactory.create())
                        .build();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return retrofit;
    }
}
