package com.example.trabajopracticoinmobiliaria.ui.contratosdetalle;

import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.trabajopracticoinmobiliaria.modelo.Contrato;
import com.example.trabajopracticoinmobiliaria.modelo.HandlerErrores;
import com.example.trabajopracticoinmobiliaria.modelo.Inmueble;
import com.example.trabajopracticoinmobiliaria.request.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ContratosDetalleViewModel extends AndroidViewModel {
    private MutableLiveData<Contrato> contrato;
    private MutableLiveData<Integer> idContrato;
    public ContratosDetalleViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Contrato> getContrato(){
        if(contrato==null){
            contrato = new MutableLiveData<>();
        }
        return contrato;
    }
    public LiveData<Integer> getIdContrato(){
        if(idContrato==null){
            idContrato = new MutableLiveData<>();
        }
        return idContrato;
    }

    public void recuperarContrato(Bundle bundle){
        int id = bundle.getInt("id");
        ApiClient.ServicioInmobiliaria si = ApiClient.getServicio();
        Call<Contrato> call = si.getContrato(ApiClient.getToken(getApplication()),id);
        call.enqueue(new Callback<Contrato>() {
            @Override
            public void onResponse(Call<Contrato> call, Response<Contrato> response) {
                if(response.isSuccessful()){
                    Log.d("contrato", "contrato onResponse: "+response.body().getIdContrato());
                    contrato.postValue(response.body());
                    idContrato.postValue(response.body().getIdContrato());
                }  else {
                    Toast.makeText(getApplication(), HandlerErrores.manejarError(response), Toast.LENGTH_LONG).show();
                }
            }
            @Override
            public void onFailure(Call<Contrato> call, Throwable t) {
                Toast.makeText(getApplication(), HandlerErrores.manejarOnFailure(t), Toast.LENGTH_LONG).show();
            }
        });
    }
}