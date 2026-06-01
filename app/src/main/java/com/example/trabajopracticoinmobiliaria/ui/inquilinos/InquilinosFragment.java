package com.example.trabajopracticoinmobiliaria.ui.inquilinos;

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

import com.example.trabajopracticoinmobiliaria.databinding.FragmentInquilinosBinding;
import com.example.trabajopracticoinmobiliaria.modelo.AdapterInquilino;

public class InquilinosFragment extends Fragment {
    private InquilinosViewModel vm;
    private FragmentInquilinosBinding b;
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        b = FragmentInquilinosBinding.inflate(inflater,container,false);
        vm = new ViewModelProvider(this).get(InquilinosViewModel.class);
        vm.getLista().observe(getViewLifecycleOwner(),lista->{
            AdapterInquilino adapter = new AdapterInquilino(lista);
            b.rvLista.setAdapter(adapter);
            GridLayoutManager glm = new GridLayoutManager(getContext(), 1, LinearLayoutManager.VERTICAL, false);
            b.rvLista.setLayoutManager(glm);
        });
        vm.recuperarLista();
        return b.getRoot();
    }

}