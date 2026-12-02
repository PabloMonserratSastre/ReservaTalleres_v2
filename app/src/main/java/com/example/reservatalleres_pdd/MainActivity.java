package com.example.reservatalleres_pdd;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private String nombre, correo, telefono;
    private boolean notificaciones, infotalleres;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // findViewById
        EditText etNombre = findViewById(R.id.etNombre);
        EditText etCorreo = findViewById(R.id.etCorreo);
        EditText etTelefono = findViewById(R.id.etTelefono);
        Switch swNotificaciones = findViewById(R.id.swNotificaciones);
        CheckBox cbInformacion = findViewById(R.id.cbInformacion);
        Button btnLimpiar = findViewById(R.id.btnLimpiar);
        Button btnContinuar = findViewById(R.id.btnContinuar);

        // SharedPreferences
        android.content.SharedPreferences preferencias = getSharedPreferences("MisReservas", MODE_PRIVATE);

        // Recuperar datos
        etNombre.setText(preferencias.getString("nombre", ""));
        etCorreo.setText(preferencias.getString("correo", ""));
        etTelefono.setText(preferencias.getString("telefono", ""));
        swNotificaciones.setChecked(preferencias.getBoolean("notificaciones", false));
        cbInformacion.setChecked(preferencias.getBoolean("infotalleres", false));

        // Limpiar
        btnLimpiar.setOnClickListener(v -> {
            etNombre.setText("");
            etCorreo.setText("");
            etTelefono.setText("");
            swNotificaciones.setChecked(false);
            cbInformacion.setChecked(false);
        });

        // Continuar y validar
        btnContinuar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                nombre = etNombre.getText().toString().trim();
                correo = etCorreo.getText().toString().trim();
                telefono = etTelefono.getText().toString().trim();
                notificaciones = swNotificaciones.isChecked();
                infotalleres = cbInformacion.isChecked();


                if (nombre.isEmpty() || correo.isEmpty() || telefono.isEmpty())
                {
                    Toast.makeText(MainActivity.this, "Debes rellenar todos los campos", Toast.LENGTH_SHORT).show();
                }
                else if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches())
                {
                    Toast.makeText(MainActivity.this, "El formato del correo electrónico no es válido", Toast.LENGTH_SHORT).show();
                }
                else
                {
                    // Guardar datos
                    preferencias.edit()
                            .putString("nombre", nombre)
                            .putString("correo", correo)
                            .putString("telefono", telefono)
                            .putBoolean("notificaciones", notificaciones)
                            .putBoolean("infotalleres", infotalleres)
                            .apply();

                    Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                    startActivity(intent);
                }
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}