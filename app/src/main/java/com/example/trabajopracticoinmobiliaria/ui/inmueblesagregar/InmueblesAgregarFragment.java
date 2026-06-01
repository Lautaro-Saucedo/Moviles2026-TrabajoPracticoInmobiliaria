package com.example.trabajopracticoinmobiliaria.ui.inmueblesagregar;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.trabajopracticoinmobiliaria.databinding.FragmentInmueblesAgregarBinding;

public class InmueblesAgregarFragment extends Fragment {
    private InmueblesAgregarViewModel vm;
    private FragmentInmueblesAgregarBinding b;
    private ActivityResultLauncher<PickVisualMediaRequest> selector;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        vm = new ViewModelProvider(this).get(InmueblesAgregarViewModel.class);
        selector = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(),uri->{
            vm.recibirFoto(uri);
        });
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        b = FragmentInmueblesAgregarBinding.inflate(inflater,container,false);
        vm.getmUri().observe(getViewLifecycleOwner(),uri -> {
            b.placeholder.setVisibility(GONE);
            b.ivFoto.setImageURI(uri);
            b.ivFoto.setVisibility(VISIBLE);
        });
        b.cvSeleccionarImagen.setOnClickListener(view->{
            selector.launch(new PickVisualMediaRequest.Builder()
                    .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE)
                    .build());
        });
        b.btGuardar.setOnClickListener(view->{
            vm.cargarInmueble(
                b.etDireccion.getText().toString(),
                b.etUso.getText().toString(),
                b.etTipo.getText().toString(),
                b.etAmbientes.getText().toString(),
                b.etSuperficie.getText().toString(),
                b.etPrecio.getText().toString()
            );
        });

        return b.getRoot();
    }


}