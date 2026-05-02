package com.example.apptea;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MensajeAdapter extends RecyclerView.Adapter<MensajeAdapter.ViewHolder> {

    private List<Mensaje> lista;

    public MensajeAdapter(List<Mensaje> lista) {
        this.lista = lista;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView izq, der;

        public ViewHolder(View itemView) {
            super(itemView);
            izq = itemView.findViewById(R.id.txtMensajeIzq);
            der = itemView.findViewById(R.id.txtMensajeDer);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_mensaje, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Mensaje m = lista.get(position);

        if (m.isEsMio()) {
            holder.der.setVisibility(View.VISIBLE);
            holder.izq.setVisibility(View.GONE);
            holder.der.setText(m.getTexto());
        } else {
            holder.izq.setVisibility(View.VISIBLE);
            holder.der.setVisibility(View.GONE);
            holder.izq.setText(m.getTexto());
        }
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}