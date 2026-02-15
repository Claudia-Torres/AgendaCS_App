package com.sena.agendacs_app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Esta línea conecta el Java con el XML. Asegúrate de que el XML se llame activity_main
        setContentView(R.layout.activity_main);

        // Referencia al botón del XML
        Button btnEntrar = findViewById(R.id.btnEntrar);

        // Mensaje de ejecución exitosa
        Toast.makeText(this, "Bienvenido a AgendaCS: Aplicación Ejecutada", Toast.LENGTH_LONG).show();

        // Configuración del clic
        btnEntrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Aquí se conectaría con la actividad de Agenda
                Toast.makeText(MainActivity.this, "Cargando Agenda de Servicios...", Toast.LENGTH_SHORT).show();
            }
        });
    }
}