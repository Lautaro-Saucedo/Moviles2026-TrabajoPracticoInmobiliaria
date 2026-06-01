package com.example.trabajopracticoinmobiliaria.ui.perfileditarcontrasenia;

import android.app.Application;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

import com.example.trabajopracticoinmobiliaria.modelo.HandlerErrores;
import com.example.trabajopracticoinmobiliaria.modelo.Inmueble;
import com.example.trabajopracticoinmobiliaria.request.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PerfilEditarContraseniaViewModel extends AndroidViewModel {
    public PerfilEditarContraseniaViewModel(@NonNull Application application) {
        super(application);
    }
    public void cambiarContrasenia(String actual, String nueva){
        if(actual.isEmpty() || nueva.isEmpty()){
            Toast.makeText(getApplication(), "Complete ambos campos", Toast.LENGTH_LONG).show();
            return;
        }
        if(actual.equals(nueva)){
            Toast.makeText(getApplication(), "La contraseña nueva no puede ser igual a la anterior", Toast.LENGTH_LONG).show();
            return;
        }
        String token = ApiClient.getToken(getApplication());
        ApiClient.ServicioInmobiliaria si = ApiClient.getServicio();
        Call<Void> call = si.cambiarContrasenia(token,actual,nueva);
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()){
                    Toast.makeText(getApplication(), "Cambio exitoso", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(getApplication(), HandlerErrores.manejarError(response), Toast.LENGTH_LONG).show();
                }
            }
            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(getApplication(), HandlerErrores.manejarOnFailure(t), Toast.LENGTH_LONG).show();
            }
        });
    }
}