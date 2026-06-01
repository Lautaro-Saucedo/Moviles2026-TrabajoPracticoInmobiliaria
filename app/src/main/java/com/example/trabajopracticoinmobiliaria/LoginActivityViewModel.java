package com.example.trabajopracticoinmobiliaria;

import static android.content.Intent.FLAG_ACTIVITY_NEW_TASK;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

import com.example.trabajopracticoinmobiliaria.modelo.HandlerErrores;
import com.example.trabajopracticoinmobiliaria.request.ApiClient;


import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivityViewModel extends AndroidViewModel {
    public LoginActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public void loguear(String correo, String clave) {
        Context context = getApplication();
        ApiClient.ServicioInmobiliaria si = ApiClient.getServicio();
        Call<String> respuesta = si.login(correo,clave);
        respuesta.enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {
                if (response.isSuccessful()){
                    String token = response.body();
                    ApiClient.setToken(context,token);
                    Intent i = new Intent(context, MainActivity.class);
                    i.addFlags(FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(i);
                }  else {
                    Toast.makeText(getApplication(), HandlerErrores.manejarError(response), Toast.LENGTH_LONG).show();
                }
            }
            @Override
            public void onFailure(Call<String> call, Throwable t) {
                Toast.makeText(getApplication(), HandlerErrores.manejarOnFailure(t), Toast.LENGTH_LONG).show();
            }
        });
    }

    public void resetear() {
        ApiClient.ServicioInmobiliaria si = ApiClient.getServicio();
        Call<Void> call = si.resetear();
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if(response.isSuccessful()){
                    Toast.makeText(getApplication(), "Contraseña reseteada con exito", Toast.LENGTH_LONG).show();
                }  else {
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
