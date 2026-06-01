package com.example.trabajopracticoinmobiliaria.ui.inquilinosdetalle;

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
import com.example.trabajopracticoinmobiliaria.modelo.Inquilino;
import com.example.trabajopracticoinmobiliaria.request.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InquilinosDetalleViewModel extends AndroidViewModel {
    private MutableLiveData<Inquilino> inquilino;
    public InquilinosDetalleViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Inquilino> getInquilino(){
        if(inquilino==null){
            inquilino = new MutableLiveData<>();
        }
        return inquilino;
    }

    public void recuperarInquilino(Bundle bundle){
        int id = bundle.getInt("id");
        ApiClient.ServicioInmobiliaria si = ApiClient.getServicio();
        Call<Contrato> call = si.getContrato(ApiClient.getToken(getApplication()),id);
        call.enqueue(new Callback<Contrato>() {
            @Override
            public void onResponse(Call<Contrato> call, Response<Contrato> response) {
                if(response.isSuccessful()){
                    inquilino.postValue(response.body().getInquilino());
                } else {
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