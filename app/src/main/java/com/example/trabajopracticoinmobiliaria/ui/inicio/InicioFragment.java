package com.example.trabajopracticoinmobiliaria.ui.inicio;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.trabajopracticoinmobiliaria.databinding.FragmentInicioBinding;
import com.google.android.gms.maps.SupportMapFragment;

public class InicioFragment extends Fragment {

    private InicioViewModel vm;
    private FragmentInicioBinding b;

    public static InicioFragment newInstance() {
        return new InicioFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        b = FragmentInicioBinding.inflate(inflater,container,false);
        vm = new ViewModelProvider(this).get(InicioViewModel.class);
        vm.getMapa().observe(getViewLifecycleOwner(),mapa->{
            ((SupportMapFragment) b.mapa.getFragment())
                    .getMapAsync(mapa);
        });
        vm.cargarMapa();

        return b.getRoot();
    }


}