package com.example.trabajopracticoinmobiliaria.ui.perfil;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.trabajopracticoinmobiliaria.modelo.Propietario;
import com.example.trabajopracticoinmobiliaria.request.ApiClient;

import java.io.IOException;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class PerfilViewModel extends AndroidViewModel {
    private MutableLiveData<Propietario> mPropietario;

    public PerfilViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Propietario> getPropietario(){
        if(mPropietario==null){
            mPropietario = new MutableLiveData<>();
        }
        return mPropietario;
    }

    public void requestPropietario(String token){
        ApiClient.ServicioInmobiliaria si = ApiClient.getServicio();
        Call<Propietario> call = si.getPropietario(token);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Propietario> call, Response<Propietario> response) {
                if(response.isSuccessful()){
                    Propietario p = response.body();
                    mPropietario.postValue(p);
                } else {
                    Log.d("ERROR", "codigo: " + response.code());
                    Log.d("ERROR", "mensaje: " + response.message());
                    Log.d("ERROR", "body: " + response.errorBody().toString());
                }
            }

            @Override
            public void onFailure(Call<Propietario> call, Throwable t) {

            }
        });

    }
}