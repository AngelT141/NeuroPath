package com.example.apptea;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.ScaleAnimation;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Fragment_Foro extends Fragment {

    RecyclerView recycler;
    EditText etMensaje;
    ImageButton btnEnviar;

    ArrayList<Mensaje> lista;
    MensajeAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_foro, container, false);

        recycler = view.findViewById(R.id.recyclerMensajes);
        etMensaje = view.findViewById(R.id.etMensaje);
        btnEnviar = view.findViewById(R.id.btnEnviar);

        lista = new ArrayList<>();
        adapter = new MensajeAdapter(lista);

        recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        recycler.setAdapter(adapter);

        // Mensajes de prueba
        lista.add(new Mensaje("Hola 👋", false));
        lista.add(new Mensaje("Bienvenido al foro", true));
        adapter.notifyDataSetChanged();

        // Botón enviar
        btnEnviar.setOnClickListener(v -> {

            ScaleAnimation scale = new ScaleAnimation(
                    1f, 0.8f,
                    1f, 0.8f,
                    ScaleAnimation.RELATIVE_TO_SELF, 0.5f,
                    ScaleAnimation.RELATIVE_TO_SELF, 0.5f
            );
            scale.setDuration(100);
            scale.setRepeatCount(1);
            scale.setRepeatMode(ScaleAnimation.REVERSE);
            v.startAnimation(scale);

            String texto = etMensaje.getText().toString().trim();

            if (!texto.isEmpty()) {
                lista.add(new Mensaje(texto, true));
                adapter.notifyItemInserted(lista.size() - 1);
                recycler.scrollToPosition(lista.size() - 1);
                etMensaje.setText("");
            }
        });

        // activar botón
        etMensaje.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                btnEnviar.setEnabled(!s.toString().trim().isEmpty());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        return view;
    }
}