package com.example.apptea;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class Activity_Main extends AppCompatActivity {

    // 🔥 Instancias únicas de fragments (NO se recrean)
    private Fragment_home homeFragment = new Fragment_home();
    private Fragment_conductas conductasFragment = new Fragment_conductas();
    private Fragment_rutina rutinaFragment = new Fragment_rutina();
    private Fragment_Recursos recursosFragment = new Fragment_Recursos();
    private Fragment_pickyeaters pickyFragment = new Fragment_pickyeaters();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        // 🔥 Fragment inicial (Home)
        if (savedInstanceState == null) {
            loadFragment(homeFragment);
        }

        bottomNav.setOnItemSelectedListener(item -> {

            Fragment fragment = null;

            if (item.getItemId() == R.id.nav_home) {
                fragment = homeFragment;

            } else if (item.getItemId() == R.id.nav_conductas) {
                fragment = conductasFragment;

            } else if (item.getItemId() == R.id.nav_rutina) {
                fragment = rutinaFragment;

            } else if (item.getItemId() == R.id.nav_resources) {
                fragment = recursosFragment;

            } else if (item.getItemId() == R.id.nav_picky_eaters) {
                fragment = pickyFragment;
            }

            if (fragment != null) {
                loadFragment(fragment);
                return true;
            }

            return false;
        });
    }

    // 🔥 Método reutilizable para cambiar fragments
    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}