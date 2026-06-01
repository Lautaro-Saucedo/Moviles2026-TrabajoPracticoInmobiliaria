package com.example.trabajopracticoinmobiliaria.ui.inquilinosdetalle;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.trabajopracticoinmobiliaria.databinding.FragmentInquilinosDetalleBinding;

public class InquilinosDetalleFragment extends Fragment {
    private InquilinosDetalleViewModel vm;
    private FragmentInquilinosDetalleBinding b;
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        b = FragmentInquilinosDetalleBinding.inflate(inflater,container,false);
        vm = new ViewModelProvider(this).get(InquilinosDetalleViewModel.class);
        vm.getInquilino().observe(getViewLifecycleOwner(),i -> {
            b.tvNombre.setText(i.getNombre());
            b.tvApellido.setText(i.getApellido());
            b.tvDni.setText(i.getDni());
            b.tvTelefono.setText(i.getTelefono());
            b.tvEmail.setText(i.getEmail());
        });
        vm.recuperarInquilino(getArguments());
        return b.getRoot();
    }



}