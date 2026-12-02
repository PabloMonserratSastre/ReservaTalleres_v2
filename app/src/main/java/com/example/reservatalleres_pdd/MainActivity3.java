package com.example.reservatalleres_pdd;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);

        // findViewById
        TextView tvNombre = findViewById(R.id.tvNombre);
        TextView tvCorreo = findViewById(R.id.tvCorreo);
        TextView tvTelefono = findViewById(R.id.tvTelefono);
        TextView tvNotificaciones = findViewById(R.id.tvNotificaciones);
        TextView tvInformacion = findViewById(R.id.tvInformacion);
        TextView tvTaller = findViewById(R.id.tvTaller);
        TextView tvModalidad = findViewById(R.id.tvModalidad);
        TextView tvPlazas = findViewById(R.id.tvPlazas);
        TextView tvMaterial = findViewById(R.id.tvMaterial);
        TextView tvCertificado = findViewById(R.id.tvCertificado);
        TextView tvFecha = findViewById(R.id.tvFecha);
        TextView tvHora = findViewById(R.id.tvHora);
        TextView tv17 = findViewById(R.id.tv17);
        Button btnVolver = findViewById(R.id.btnVolver);
        Button btnEnviar = findViewById(R.id.btnEnviar);

        // SharedPreferences
        android.content.SharedPreferences preferencias = getSharedPreferences("MisReservas", MODE_PRIVATE);

        // Mostrar resumen
        tvNombre.setText("Nombre: " + preferencias.getString("nombre", ""));
        tvCorreo.setText("Correo: " + preferencias.getString("correo", ""));
        tvTelefono.setText("Teléfono: " + preferencias.getString("telefono", ""));
        tvNotificaciones.setText("Notificaciones: " + (preferencias.getBoolean("notificaciones", false) ? "Sí" : "No"));
        tvInformacion.setText("Información de talleres: " + (preferencias.getBoolean("infotalleres", false) ? "Sí" : "No"));
        tvTaller.setText("Taller: " + (preferencias.getString("taller", "")));
        tvModalidad.setText("Modalidad: " + (preferencias.getBoolean("rbPresencial", false) ? "Presencial" : "Online"));
        tvPlazas.setText("Plazas: " + (preferencias.getString("plazas", "")));
        tvMaterial.setText("Material: " + (preferencias.getBoolean("checkBoxMat", false) ? "Sí" : "No"));
        tvCertificado.setText("Certificado: " + (preferencias.getBoolean("checkBoxCert", false) ? "Sí" : "No"));
        tvFecha.setText("Fecha: " + (preferencias.getString("fecha", "")));
        tvHora.setText("Hora: " + (preferencias.getString("hora", "")));
        tv17.setText("Condiciones aceptadas: " + (preferencias.getBoolean("checkBoxCond", false) ? "Sí" : "No"));

        // Volver
        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Enviar reserva
        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity3.this, "Reserva enviada correctamente", Toast.LENGTH_SHORT).show();
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}