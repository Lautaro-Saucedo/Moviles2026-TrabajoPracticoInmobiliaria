package com.example.trabajopracticoinmobiliaria.ui.perfil;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.trabajopracticoinmobiliaria.R;
import com.example.trabajopracticoinmobiliaria.databinding.FragmentPerfilBinding;
import com.example.trabajopracticoinmobiliaria.modelo.Propietario;
import com.example.trabajopracticoinmobiliaria.request.ApiClient;

public class PerfilFragment extends Fragment {

    private PerfilViewModel vm;
    private FragmentPerfilBinding b;

    public static PerfilFragment newInstance() {
        return new PerfilFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        b = FragmentPerfilBinding.inflate(inflater,container,false);
        return b.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState){
        super.onViewCreated(view,savedInstanceState);
        vm = new ViewModelProvider(this).get(PerfilViewModel.class);
        b.btEditar.setEnabled(false);
        Bundle bundle = new Bundle();
        vm.getPropietario().observe(getViewLifecycleOwner(),p -> {
            b.tvNombre.setText(p.getNombre());
            b.tvApellido.setText(p.getApellido());
            b.tvDni.setText(p.getDni());
            b.tvTelefono.setText(p.getTelefono());
            b.tvEmail.setText(p.getEmail());
            bundle.putSerializable("p",p);
            b.btEditar.setEnabled(true);
        });
        vm.requestPropietario(ApiClient.getToken(getActivity()));
        b.btEditar.setOnClickListener(v->{
            NavController nav = Navigation.findNavController(v);
            nav.navigate(R.id.action_nav_perfil_to_nav_perfil_editar, bundle);
        });
        b.btCambiarContrasenia.setOnClickListener(v->{
            NavController nav = Navigation.findNavController(v);
            nav.navigate(R.id.action_nav_perfil_to_nav_perfil_editar_contrasenia);
        });
    }

}