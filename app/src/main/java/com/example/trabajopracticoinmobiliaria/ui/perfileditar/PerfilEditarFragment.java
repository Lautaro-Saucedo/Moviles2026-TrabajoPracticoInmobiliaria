package com.example.trabajopracticoinmobiliaria.ui.perfileditar;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.trabajopracticoinmobiliaria.R;
import com.example.trabajopracticoinmobiliaria.databinding.FragmentPerfilEditarBinding;
import com.example.trabajopracticoinmobiliaria.modelo.Propietario;
import com.example.trabajopracticoinmobiliaria.ui.inquilinos.InquilinosViewModel;

public class PerfilEditarFragment extends Fragment {

    private PerfilEditarViewModel vm;
    private FragmentPerfilEditarBinding b;

    public static PerfilEditarFragment newInstance() {
        return new PerfilEditarFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        b = FragmentPerfilEditarBinding.inflate(inflater,container,false);
        vm = new ViewModelProvider(this).get(PerfilEditarViewModel.class);
        vm.getPropietario().observe(getViewLifecycleOwner(),propietario -> {
            b.etNombre.setText(propietario.getNombre());
            b.etApellido.setText(propietario.getApellido());
            b.etDni.setText(propietario.getDni());
            b.etTelefono.setText(propietario.getTelefono());
            b.etEmail.setText(propietario.getEmail());
        });
        vm.recuperarPropietario(getArguments());
        b.btActualizar.setOnClickListener(view->{
            vm.actualizarPropietario(
                    b.etNombre.getText().toString(),
                    b.etApellido.getText().toString(),
                    b.etDni.getText().toString(),
                    b.etTelefono.getText().toString(),
                    b.etEmail.getText().toString()
            );
        });
        return b.getRoot();
    }


}