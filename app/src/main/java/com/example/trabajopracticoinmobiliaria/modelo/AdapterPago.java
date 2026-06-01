package com.example.trabajopracticoinmobiliaria.modelo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

import com.example.trabajopracticoinmobiliaria.databinding.CardPagoBinding;

import java.util.List;

public class AdapterPago extends RecyclerView.Adapter<AdapterPago.ViewHolderPago>{
    private List<Pago> lista;
    public AdapterPago(List<Pago> lista){
        this.lista=lista;
    }
    @NonNull
    @Override
    public ViewHolderPago onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater li = LayoutInflater.from(parent.getContext());
        CardPagoBinding b = CardPagoBinding.inflate(li,parent,false);
        return new ViewHolderPago(b.getRoot());
    }
    @Override
    public int getItemCount() {
        return lista.size();
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolderPago holder, int position) {
        Pago p = lista.get(position);
        holder.b.tvFecha.setText(p.getFechaPago());
        holder.b.tvMonto.setText("$ "+p.getMonto());
        holder.b.tvDetalle.setText(p.getDetalle());
    }
    public static class ViewHolderPago extends ViewHolder {
        private CardPagoBinding b;
        public ViewHolderPago(@NonNull View itemView) {
            super(itemView);
            b= CardPagoBinding.bind(itemView);

        }
    }

}
