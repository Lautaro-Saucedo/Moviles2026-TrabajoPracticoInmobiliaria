package com.example.trabajopracticoinmobiliaria.ui.inmuebles;


import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.trabajopracticoinmobiliaria.R;
import com.example.trabajopracticoinmobiliaria.databinding.FragmentInmueblesBinding;
import com.example.trabajopracticoinmobiliaria.modelo.AdapterInmueble;

import java.util.ArrayList;

public class InmueblesFragment extends Fragment {
    private InmueblesViewModel vm;
    private FragmentInmueblesBinding b;
    public static InmueblesFragment newInstance() {
        return new InmueblesFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        b = FragmentInmueblesBinding.inflate(inflater,container,false);
        vm = new ViewModelProvider(this).get(InmueblesViewModel.class);
        AdapterInmueble adapter = new AdapterInmueble(new ArrayList<>());
        GridLayoutManager glm = new GridLayoutManager(getContext(), 1, LinearLayoutManager.VERTICAL, false);
        b.rvLista.setLayoutManager(glm);
        b.rvLista.setAdapter(adapter);

        vm.getLista().observe(getViewLifecycleOwner(),lista->{
            adapter.setLista(lista);
            adapter.notifyDataSetChanged();
        });
        b.fabAgregar.setOnClickListener(view->{
            NavController nav = Navigation.findNavController(view);
            nav.navigate(R.id.action_nav_inmuebles_to_nav_inmuebles_agregar);
        });
        b.fabOrdenar.setOnClickListener(view-> {
            vm.ordenarPorAntiguedad();
        });
        vm.recuperarLista();
        return b.getRoot();
    }


}