package com.example.trabajopracticoinmobiliaria.ui.pagos;

import android.app.Application;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.trabajopracticoinmobiliaria.modelo.HandlerErrores;
import com.example.trabajopracticoinmobiliaria.modelo.Pago;
import com.example.trabajopracticoinmobiliaria.request.ApiClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PagosViewModel extends AndroidViewModel {
    private MutableLiveData<List<Pago>> lista;
    public PagosViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<List<Pago>> getLista() {
        if(lista==null){
            lista = new MutableLiveData<>();
        }
        return lista;
    }

    public void recuperarLista(Bundle bundle){
        int id = bundle.getInt("id");
        ApiClient.ServicioInmobiliaria si = ApiClient.getServicio();
        Call<List<Pago>> call = si.getPagos(ApiClient.getToken(getApplication()),id);
        call.enqueue(new Callback<List<Pago>>() {
            @Override
            public void onResponse(Call<List<Pago>> call, Response<List<Pago>> response) {
                if(response.isSuccessful()){
                    lista.postValue(response.body());
                } else {
                    Toast.makeText(getApplication(), HandlerErrores.manejarError(response), Toast.LENGTH_LONG).show();
                }
            }
            @Override
            public void onFailure(Call<List<Pago>> call, Throwable t) {
                Toast.makeText(getApplication(), HandlerErrores.manejarOnFailure(t), Toast.LENGTH_LONG).show();
            }
        });
    }
}