package com.example.trabajopracticoinmobiliaria.ui.contratosdetalle;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.bumptech.glide.Glide;
import com.example.trabajopracticoinmobiliaria.R;
import com.example.trabajopracticoinmobiliaria.databinding.FragmentContratosDetalleBinding;
import com.example.trabajopracticoinmobiliaria.request.ApiClient;

public class ContratosDetalleFragment extends Fragment {
    private ContratosDetalleViewModel vm;
    private FragmentContratosDetalleBinding b;
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        b = FragmentContratosDetalleBinding.inflate(inflater,container,false);
        vm = new ViewModelProvider(this).get(ContratosDetalleViewModel.class);
        Bundle bundle = new Bundle();
        vm.getContrato().observe(getViewLifecycleOwner(),c->{
            String imagen = ApiClient.BASE_URL + c.getInmueble().getImagen().replace("\\","/");
            Glide.with(ContratosDetalleFragment.this).load(imagen).into(b.ivFoto);
            b.tvDireccion.setText(c.getInmueble().getDireccion());
            b.tvInquilino.setText(c.getInquilino().getNombreCompleto());
            b.tvInicio.setText(c.getFechaInicio());
            b.tvFin.setText(c.getFechaFinalizacion());
            b.tvPrecio.setText(c.getMontoAlquiler()+"");
        });
        vm.getIdContrato().observe(getViewLifecycleOwner(),id->{
            bundle.putInt("id",id);
            Log.d("contrato", "id de contrato: "+id);
            b.btPagos.setEnabled(true);
        });
        vm.recuperarContrato(getArguments());
        b.btPagos.setOnClickListener(view->{
            Navigation.findNavController(view).navigate(R.id.action_nav_contratos_detalle_to_nav_pagos,bundle);
        });
        return b.getRoot();
    }
}