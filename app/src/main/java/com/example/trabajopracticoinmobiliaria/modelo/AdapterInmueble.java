package com.example.trabajopracticoinmobiliaria.modelo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

import com.bumptech.glide.Glide;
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
    }
    public static class ViewHolderInmueble extends ViewHolder {
        private CardInmuebleBinding b;
        public ViewHolderInmueble(@NonNull View itemView) {
            super(itemView);
            b= CardInmuebleBinding.bind(itemView);

        }
    }

}
