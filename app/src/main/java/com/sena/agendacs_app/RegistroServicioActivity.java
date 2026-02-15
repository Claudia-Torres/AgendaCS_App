package com.sena.agendacs_app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.sena.agendacs_app.R;
import com.sena.agendacs_app.config.ConfiguracionServidor;
import com.sena.agendacs_app.controller.ServicioApi;
import com.sena.agendacs_app.model.Servicio;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegistroServicioActivity extends AppCompatActivity {

    private Spinner spinnerCliente, spinnerZona, spinnerTecnico;
    private EditText txtDescripcion;
    private Button btnRegistrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inicializarComponentes();

        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validarFormulario()) {
                    procesarRegistro();
                }
            }
        });
    }

    private void inicializarComponentes() {
        spinnerCliente = findViewById(R.id.spinnerCliente);
        spinnerZona = findViewById(R.id.spinnerZona);
        spinnerTecnico = findViewById(R.id.spinnerTecnico);
        txtDescripcion = findViewById(R.id.txtDescripcion);
        btnRegistrar = findViewById(R.id.btnEntrar);
    }

    private boolean validarFormulario() {
        String desc = txtDescripcion.getText().toString().trim();

        if (spinnerCliente.getSelectedItemPosition() == 0 ||
                spinnerZona.getSelectedItemPosition() == 0 ||
                spinnerTecnico.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Debe seleccionar Cliente, Zona y Técnico", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (desc.isEmpty()) {
            txtDescripcion.setError("La descripción es obligatoria");
            return false;
        }
        return true;
    }

    private void procesarRegistro() {
        // 1. Captura de datos
        String cliente = spinnerCliente.getSelectedItem().toString();
        String zona = spinnerZona.getSelectedItem().toString();
        String tecnico = spinnerTecnico.getSelectedItem().toString();
        String desc = txtDescripcion.getText().toString();

        Servicio nuevoServicio = new Servicio(cliente, zona, tecnico, desc);

        // 2. LLAMADA AL SERVIDOR (Punto 19)
        // Obtenemos la instancia de la API desde nuestra configuración
        ServicioApi api = ConfiguracionServidor.getCliente().create(ServicioApi.class);
        Call<Void> call = api.guardarServicio(nuevoServicio);

        // Ejecución asíncrona para no bloquear la pantalla del celular
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(RegistroServicioActivity.this,
                            "¡Éxito! Servicio guardado en la nube", Toast.LENGTH_LONG).show();
                    limpiarFormulario();
                } else {
                    Toast.makeText(RegistroServicioActivity.this,
                            "Error del servidor: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Log.e("API_ERROR", t.getMessage());
                Toast.makeText(RegistroServicioActivity.this,
                        "Error de conexión: Verifique el servidor", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void limpiarFormulario() {
        spinnerCliente.setSelection(0);
        spinnerZona.setSelection(0);
        spinnerTecnico.setSelection(0);
        txtDescripcion.setText("");
    }
}