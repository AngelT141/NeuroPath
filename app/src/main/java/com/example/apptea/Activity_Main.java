package com.example.apptea;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class Activity_Main extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        // Fragment inicial
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new Fragment_home())
                .commit();

        bottomNav.setOnItemSelectedListener(item -> {

            Fragment fragment = null;

            if (item.getItemId() == R.id.nav_home) {
                fragment = new Fragment_home();

            } else if (item.getItemId() == R.id.nav_conductas) {
                fragment = new Fragment_conductas();

            } else if (item.getItemId() == R.id.nav_rutina) {
                fragment = new Fragment_rutina();

            } else if (item.getItemId() == R.id.nav_resources) {
                fragment = new Fragment_Recursos();

            } else if (item.getItemId() == R.id.nav_picky_eaters) {
                fragment = new Fragment_pickyeaters();
            }

            if (fragment != null) {
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, fragment)
                        .commit();
            }

            return true;
        });
    }
}