package com.example.trabajopracticoinmobiliaria.ui.inquilinos;

import android.app.Application;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.trabajopracticoinmobiliaria.modelo.HandlerErrores;
import com.example.trabajopracticoinmobiliaria.modelo.Inmueble;
import com.example.trabajopracticoinmobiliaria.request.ApiClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InquilinosViewModel extends AndroidViewModel {
    private MutableLiveData<List<Inmueble>> lista;
    public InquilinosViewModel(@NonNull Application application) {
        super(application);
    }
    public LiveData<List<Inmueble>> getLista(){
        if(lista==null){
            lista = new MutableLiveData<>();
        }
        return lista;
    }

    public void recuperarLista(){
        String token = ApiClient.getToken(getApplication());
        ApiClient.ServicioInmobiliaria si = ApiClient.getServicio();
        Call<List<Inmueble>> call = si.getInmueblesAlquilados(token);
        call.enqueue(new Callback<List<Inmueble>>() {
            @Override
            public void onResponse(Call<List<Inmueble>> call, Response<List<Inmueble>> response) {
                if(response.isSuccessful()){
                    lista.postValue(response.body());
                }  else {
                    Toast.makeText(getApplication(), HandlerErrores.manejarError(response), Toast.LENGTH_LONG).show();
                }
            }
            @Override
            public void onFailure(Call<List<Inmueble>> call, Throwable t) {
                Toast.makeText(getApplication(), HandlerErrores.manejarOnFailure(t), Toast.LENGTH_LONG).show();
            }
        });
    }



}