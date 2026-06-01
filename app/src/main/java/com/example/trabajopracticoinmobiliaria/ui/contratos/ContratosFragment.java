package com.example.trabajopracticoinmobiliaria.ui.contratos;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.trabajopracticoinmobiliaria.databinding.FragmentContratosBinding;
import com.example.trabajopracticoinmobiliaria.modelo.AdapterContrato;

public class ContratosFragment extends Fragment {

    private ContratosViewModel vm;
    private FragmentContratosBinding b;

    public static ContratosFragment newInstance() {
        return new ContratosFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        b = FragmentContratosBinding.inflate(inflater,container,false);
        vm = new ViewModelProvider(this).get(ContratosViewModel.class);
        vm.getLista().observe(getViewLifecycleOwner(),lista->{
            AdapterContrato adapter = new AdapterContrato(lista);
            b.rvLista.setAdapter(adapter);
            GridLayoutManager glm = new GridLayoutManager(getContext(), 1, LinearLayoutManager.VERTICAL, false);
            b.rvLista.setLayoutManager(glm);
        });
        vm.recuperarLista();
        return b.getRoot();
    }


}