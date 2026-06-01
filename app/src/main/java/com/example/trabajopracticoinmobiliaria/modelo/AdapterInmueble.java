package com.example.trabajopracticoinmobiliaria.modelo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

import com.bumptech.glide.Glide;
import com.example.trabajopracticoinmobiliaria.R;
import com.example.trabajopracticoinmobiliaria.databinding.CardInmuebleBinding;
import com.example.trabajopracticoinmobiliaria.request.ApiClient;

import java.util.List;

public class AdapterInmueble extends RecyclerView.Adapter<AdapterInmueble.ViewHolderInmueble>{
    private List<Inmueble> lista;
    public AdapterInmueble (List<Inmueble> lista){
        this.lista=lista;
    }
    @NonNull
    @Override
    public ViewHolderInmueble onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater li = LayoutInflater.from(parent.getContext());
        CardInmuebleBinding b = CardInmuebleBinding.inflate(li,parent,false);
        return new ViewHolderInmueble(b.getRoot());
    }
    @Override
    public int getItemCount() {
        return lista.size();
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolderInmueble holder, int position) {
        Inmueble i = lista.get(position);
        String imagen = ApiClient.BASE_URL + i.getImagen().replace("\\","/");
        Glide.with(holder.itemView.getContext()).load(imagen).into(holder.b.ivFoto);
        holder.b.tvDireccion.setText(i.getDireccion());
        holder.b.tvPrecio.setText("$ "+ i.getValor());
        holder.b.tvDisponible.setText(i.getDisponible() ? "Disponible" : "No Disponible");
        holder.b.tvDisponible.setBackgroundResource(i.getDisponible() ? R.drawable.bg_disponible : R.drawable.bg_no_disponible);
        int icono = i.getDisponible() ? R.drawable.outline_check_circle_24 : R.drawable.outline_cancel_24;
        holder.b.tvDisponible.setCompoundDrawablesRelativeWithIntrinsicBounds(icono,0,0,0);
        holder.b.cardview.setOnClickListener(view->{
            Bundle bundle = new Bundle();
            bundle.putSerializable("inmueble",i);
            Navigation.findNavController(view).navigate(R.id.action_nav_inmuebles_to_nav_inmuebles_detalle,bundle);
        });
    }

    public void setLista(List<Inmueble> lista) {
        this.lista = lista;
    }

    public static class ViewHolderInmueble extends ViewHolder {
        private CardInmuebleBinding b;
        public ViewHolderInmueble(@NonNull View itemView) {
            super(itemView);
            b= CardInmuebleBinding.bind(itemView);

        }
    }

}
