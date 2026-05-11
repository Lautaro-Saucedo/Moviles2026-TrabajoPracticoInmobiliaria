package com.example.trabajopracticoinmobiliaria;

import static android.content.Intent.FLAG_ACTIVITY_NEW_TASK;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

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
                } else {
                    Log.d("onResponse", "onResponse: "+response.errorBody().toString());
                }
            }

            @Override
            public void onFailure(Call<String> call, Throwable t) {

            }
        });
    }
}
