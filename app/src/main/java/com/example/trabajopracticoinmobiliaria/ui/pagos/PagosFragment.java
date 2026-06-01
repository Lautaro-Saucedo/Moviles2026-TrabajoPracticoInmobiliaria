package com.example.trabajopracticoinmobiliaria.ui.pagos;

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

import com.example.trabajopracticoinmobiliaria.databinding.FragmentPagosBinding;
import com.example.trabajopracticoinmobiliaria.modelo.AdapterPago;

public class PagosFragment extends Fragment {
    private PagosViewModel vm;
    private FragmentPagosBinding b;
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        b = FragmentPagosBinding.inflate(inflater,container,false);
        vm = new ViewModelProvider(this).get(PagosViewModel.class);
        vm.getLista().observe(getViewLifecycleOwner(),lista->{
            AdapterPago adapter = new AdapterPago(lista);
            b.rvLista.setAdapter(adapter);
            GridLayoutManager glm = new GridLayoutManager(getContext(), 1, LinearLayoutManager.VERTICAL, false);
            b.rvLista.setLayoutManager(glm);
        });
        vm.recuperarLista(getArguments());
        return b.getRoot();
    }



}