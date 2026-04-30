package com.example.apptea;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Activity_Registro extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        TextView txtIniciarSesion = findViewById(R.id.txtiniciarsesion);

        txtIniciarSesion.setOnClickListener(v -> {
            Intent intent = new Intent(Activity_Registro.this, Activity_Login.class);
            startActivity(intent);
        });
    }
}