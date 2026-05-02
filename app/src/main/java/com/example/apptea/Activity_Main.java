package com.example.apptea;

import android.os.Bundle;
import android.widget.PopupMenu;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class Activity_Main extends AppCompatActivity {

    private Fragment_home homeFragment = new Fragment_home();
    private Fragment_conductas conductasFragment = new Fragment_conductas();
    private Fragment_rutina rutinaFragment = new Fragment_rutina();
    private Fragment_Recursos recursosFragment = new Fragment_Recursos();
    private Fragment_pickyeaters pickyFragment = new Fragment_pickyeaters();
    private Fragment_Foro foroFragment = new Fragment_Foro(); // 🔥 NUEVO

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        if (savedInstanceState == null) {
            loadFragment(homeFragment);
        }

        bottomNav.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                loadFragment(homeFragment);
                return true;

            } else if (id == R.id.nav_conductas) {
                loadFragment(conductasFragment);
                return true;

            } else if (id == R.id.nav_rutina) {
                loadFragment(rutinaFragment);
                return true;

            } else if (id == R.id.nav_foro) {
                loadFragment(foroFragment); // 🔥 CAMBIO AQUÍ
                return true;

            } else if (id == R.id.nav_more) {

                PopupMenu popup = new PopupMenu(this, bottomNav);
                popup.getMenuInflater().inflate(R.menu.menu_more, popup.getMenu());

                popup.setOnMenuItemClickListener(menuItem -> {

                    if (menuItem.getItemId() == R.id.nav_resources) {
                        loadFragment(recursosFragment);
                        return true;

                    } else if (menuItem.getItemId() == R.id.nav_picky_eaters) {
                        loadFragment(pickyFragment);
                        return true;
                    }

                    return false;
                });

                popup.show();
                return true;
            }

            return false;
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}