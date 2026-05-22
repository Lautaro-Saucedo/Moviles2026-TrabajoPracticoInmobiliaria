package com.example.trabajopracticoinmobiliaria.ui.perfileditarcontrasenia;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.trabajopracticoinmobiliaria.R;
import com.example.trabajopracticoinmobiliaria.databinding.FragmentPerfilEditarContraseniaBinding;

public class PerfilEditarContraseniaFragment extends Fragment {

    private PerfilEditarContraseniaViewModel vm;
    private FragmentPerfilEditarContraseniaBinding b;

    public static PerfilEditarContraseniaFragment newInstance() {
        return new PerfilEditarContraseniaFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        b = FragmentPerfilEditarContraseniaBinding.inflate(inflater,container,false);
        vm = new ViewModelProvider(this).get(PerfilEditarContraseniaViewModel.class);
        b.btCambiar.setOnClickListener(view->{
            vm.cambiarContrasenia(b.etActual.getText().toString(), b.etNueva.getText().toString());
        });
        return b.getRoot();
    }


}