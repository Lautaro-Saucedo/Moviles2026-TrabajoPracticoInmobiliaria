package com.example.trabajopracticoinmobiliaria.modelo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

import com.bumptech.glide.Glide;
import com.example.trabajopracticoinmobiliaria.R;
import com.example.trabajopracticoinmobiliaria.databinding.CardInmuebleAltBinding;
import com.example.trabajopracticoinmobiliaria.request.ApiClient;

import java.util.List;

public class AdapterInquilino extends RecyclerView.Adapter<AdapterInquilino.ViewHolderInmueble>{
    private List<Inmueble> lista;
    public AdapterInquilino(List<Inmueble> lista){
        this.lista=lista;
    }
    @NonNull
    @Override
    public ViewHolderInmueble onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater li = LayoutInflater.from(parent.getContext());
        CardInmuebleAltBinding b = CardInmuebleAltBinding.inflate(li,parent,false);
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
        holder.b.cardview.setOnClickListener(view->{
            Bundle bundle = new Bundle();
            bundle.putInt("id",i.getIdInmueble());
            Navigation.findNavController(view).navigate(R.id.action_nav_inquilinos_to_nav_inquilinos_detalle,bundle);
        });
    }
    public static class ViewHolderInmueble extends ViewHolder {
        private CardInmuebleAltBinding b;
        public ViewHolderInmueble(@NonNull View itemView) {
            super(itemView);
            b= CardInmuebleAltBinding.bind(itemView);
        }
    }
}
