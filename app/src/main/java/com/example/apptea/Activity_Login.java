package com.example.apptea;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Activity_Login extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        Button btnIniciarSesion = findViewById(R.id.iniciarses);
        btnIniciarSesion.setOnClickListener(view -> {
            Intent intent = new Intent(Activity_Login.this, Activity_Main.class);
            startActivity(intent);
        });

        TextView txtRegistro = findViewById(R.id.txtRegistro);
        txtRegistro.setOnClickListener(v -> {
            Intent intent = new Intent(Activity_Login.this, Activity_Registro.class);
            startActivity(intent);
        });
    }
}