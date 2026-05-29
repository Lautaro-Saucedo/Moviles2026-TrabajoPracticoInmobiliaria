package com.example.trabajopracticoinmobiliaria.ui.inmueblesdetalle;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.bumptech.glide.Glide;
import com.example.trabajopracticoinmobiliaria.databinding.FragmentInmueblesDetalleBinding;
import com.example.trabajopracticoinmobiliaria.request.ApiClient;

public class InmueblesDetalleFragment extends Fragment {

    private InmueblesDetalleViewModel vm;
    private FragmentInmueblesDetalleBinding b;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        b = FragmentInmueblesDetalleBinding.inflate(inflater,container,false);
        vm = new ViewModelProvider(this).get(InmueblesDetalleViewModel.class);
        vm.getInmueble().observe(getViewLifecycleOwner(),inmueble -> {
            String imagen = ApiClient.BASE_URL + inmueble.getImagen();
            Glide.with(InmueblesDetalleFragment.this).load(imagen).into(b.ivFoto);
            b.tvDireccion.setText(inmueble.getDireccion());
            b.tvUso.setText(inmueble.getUso());
            b.tvAmbientes.setText(inmueble.getAmbientes()+"");
            b.tvPrecio.setText("$ "+inmueble.getValor());
            b.tvSuperficie.setText(inmueble.getSuperficie()+" m²");
            b.tvTipo.setText(inmueble.getTipo());
        });
        vm.getDisponible().observe(getViewLifecycleOwner(),ed->{
            b.tvDisponible.setText(ed.getTexto());
            b.tvDisponible.setCompoundDrawablesRelativeWithIntrinsicBounds(ed.getIcono(),0,0,0);
            b.tvDisponible.setBackgroundResource(ed.getFondo());
        });
        b.btCambiarDisponibilidad.setOnClickListener(view->{
            vm.cambiarDisponibilidad();
            b.tvDisponible.animate()
                .setStartDelay(500)
                .scaleX(1.08f)
                .scaleY(1.08f)
                .setDuration(120)
                .withEndAction(() ->
                    b.tvDisponible.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(120)
                        .start()
                )
                .start();
        });
        vm.recuperarInmueble(getArguments());
        return b.getRoot();
    }
}