package com.example.apptea;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class Activity_Main extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnvideo = findViewById(R.id.btnvideo);
        btnvideo.setOnClickListener(view -> {
            Intent intent = new Intent(Activity_Main.this, Fragment_pickyeaters.class);
            startActivity(intent);
        });
    }
}