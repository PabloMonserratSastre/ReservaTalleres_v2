package com.example.reservatalleres_pdd;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    String plazas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        // findViewById
        Spinner spTaller = findViewById(R.id.spTaller);
        RadioButton rbPresencial = findViewById(R.id.rbPresencial);
        RadioButton rbOnline = findViewById(R.id.rbOnline);
        EditText etPlazas = findViewById(R.id.etPlazas);
        CheckBox cbMaterial = findViewById(R.id.cbMaterial);
        CheckBox cbCertificado = findViewById(R.id.cbCertificado);
        CheckBox cbCondiciones = findViewById(R.id.cbCondiciones);
        DatePicker dpFecha = findViewById(R.id.dpFecha);
        TimePicker tpHora = findViewById(R.id.tpHora);
        Button btnAnterior = findViewById(R.id.btnAnterior);
        Button btnLimpiar = findViewById(R.id.btnLimpiar);
        Button btnRevisar = findViewById(R.id.btnRevisar);

        // SharedPreferences
        android.content.SharedPreferences preferencias = getSharedPreferences("MisReservas", MODE_PRIVATE);

        // Spinner
        String[] talleres = {"Selecciona un taller", "Programación Android", "Diseño gráfico", "Fotografía", "Robótica"};

        spTaller.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, talleres));

        // Recuperar reserva
        etPlazas.setText(preferencias.getString("plazas", ""));

        String tallerGuardado = preferencias.getString("taller", "");

        for (int i = 0; i < talleres.length; i++) {
            if (talleres[i].equals(tallerGuardado)) {
                spTaller.setSelection(i);
                break;
            }
        }

        if (preferencias.contains("rbPresencial")) {
            if (preferencias.getBoolean("rbPresencial", false)) {
                rbPresencial.setChecked(true);
            } else {
                rbOnline.setChecked(true);
            }
        }

        cbMaterial.setChecked(preferencias.getBoolean("checkBoxMat", false));

        cbCertificado.setChecked(preferencias.getBoolean("checkBoxCert", false));

        cbCondiciones.setChecked(preferencias.getBoolean("checkBoxCond", false));

        String fechaGuardada = preferencias.getString("fecha", "");

        if (!fechaGuardada.isEmpty()) {
            String[] partes = fechaGuardada.split("/");

            int dia = Integer.parseInt(partes[0]);
            int mes = Integer.parseInt(partes[1]);
            int anio = Integer.parseInt(partes[2]);

            dpFecha.updateDate(anio, mes - 1, dia);
        }

        String horaGuardada = preferencias.getString("hora", "");

        if (!horaGuardada.isEmpty()) {
            String[] partesHora = horaGuardada.split(":");
            tpHora.setHour(Integer.parseInt(partesHora[0]));
            tpHora.setMinute(Integer.parseInt(partesHora[1]));
        }

        dpFecha.setMinDate(System.currentTimeMillis());

        tpHora.setIs24HourView(true);

        // Limpiar
        btnLimpiar.setOnClickListener(v -> {
            spTaller.setSelection(0);
            rbPresencial.setChecked(false);
            rbOnline.setChecked(false);
            etPlazas.setText("");
            cbMaterial.setChecked(false);
            cbCertificado.setChecked(false);
            dpFecha.setMinDate(System.currentTimeMillis());
            tpHora.setHour(12);
            tpHora.setMinute(0);
            cbCondiciones.setChecked(false);
        });

        // Revisar y validar
        btnRevisar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                plazas = etPlazas.getText().toString().trim();

                if (spTaller.getSelectedItemPosition() == 0 || plazas.isEmpty() || (!rbPresencial.isChecked() && !rbOnline.isChecked()))
                {
                    Toast.makeText(MainActivity2.this, "Debes rellenar todos los campos", Toast.LENGTH_SHORT).show();
                }
                else if (!cbCondiciones.isChecked())
                {
                    Toast.makeText(MainActivity2.this, "Debes aceptar las condiciones de inscripción", Toast.LENGTH_SHORT).show();
                } else if (Integer.parseInt(plazas) < 1 || Integer.parseInt(plazas) > 10)
                {
                    Toast.makeText(MainActivity2.this, "El número de plazas debe estar entre 1 y 10", Toast.LENGTH_SHORT).show();
                }
                else
                {
                    Intent intent = new Intent(MainActivity2.this, MainActivity3.class);
                    startActivity(intent);

                    // Guardar reserva
                    preferencias.edit()
                            .putString("taller", spTaller.getSelectedItem().toString())
                            .putBoolean("rbPresencial", rbPresencial.isChecked())
                            .putString("plazas", plazas)
                            .putBoolean("checkBoxMat", cbMaterial.isChecked())
                            .putBoolean("checkBoxCert", cbCertificado.isChecked())
                            .putString("fecha", dpFecha.getDayOfMonth() + "/" + (dpFecha.getMonth() + 1) + "/" + dpFecha.getYear())
                            .putString("hora", tpHora.getHour() + ":" + tpHora.getMinute())
                            .putBoolean("checkBoxCond", cbCondiciones.isChecked())
                            .apply();
                }
            }
        });
        btnAnterior.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                preferencias.edit()
                        .putString("taller", spTaller.getSelectedItem().toString())
                        .putBoolean("rbPresencial", rbPresencial.isChecked())
                        .putString("plazas", etPlazas.getText().toString().trim())
                        .putBoolean("checkBoxMat", cbMaterial.isChecked())
                        .putBoolean("checkBoxCert", cbCertificado.isChecked())
                        .putString("fecha", dpFecha.getDayOfMonth() + "/" + (dpFecha.getMonth() + 1) + "/" + dpFecha.getYear())
                        .putString("hora", tpHora.getHour() + ":" + tpHora.getMinute())
                        .putBoolean("checkBoxCond", cbCondiciones.isChecked())
                        .apply();
                finish();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}