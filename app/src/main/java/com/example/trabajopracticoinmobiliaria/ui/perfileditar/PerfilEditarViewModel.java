package com.example.trabajopracticoinmobiliaria.ui.perfileditar;

import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.trabajopracticoinmobiliaria.modelo.HandlerErrores;
import com.example.trabajopracticoinmobiliaria.modelo.Inmueble;
import com.example.trabajopracticoinmobiliaria.modelo.Propietario;
import com.example.trabajopracticoinmobiliaria.request.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PerfilEditarViewModel extends AndroidViewModel {
    private MutableLiveData<Propietario> mPropietario;
    public PerfilEditarViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Propietario> getPropietario(){
        if(mPropietario==null){
            mPropietario = new MutableLiveData<>();
        }
        return mPropietario;
    }

    public void recuperarPropietario(Bundle b){
        Propietario p = (Propietario) b.getSerializable("p");
        mPropietario.setValue(p);
    }

    public void actualizarPropietario(String nombre, String apellido, String dni, String telefono, String email){
        if(nombre.isEmpty() || apellido.isEmpty() || dni.isEmpty() || telefono.isEmpty() || email.isEmpty()){
            Toast.makeText(getApplication(), "Complete todos los campos.", Toast.LENGTH_LONG).show();
            return;
        }
        Propietario p = mPropietario.getValue();
        p.setNombre(nombre);
        p.setApellido(apellido);
        p.setDni(dni);
        p.setTelefono(telefono);
        p.setEmail(email);
        p.setClave(null);
        String token = ApiClient.getToken(getApplication());
        ApiClient.ServicioInmobiliaria si = ApiClient.getServicio();
        Call<Propietario> call = si.putPropietario(token,p);
        call.enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<Propietario> call, Response<Propietario> response) {
                if (response.isSuccessful()){
                    Propietario nuevo = response.body();
                    mPropietario.postValue(nuevo);
                    Toast.makeText(getApplication(), "Actualizacion exitosa", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(getApplication(), HandlerErrores.manejarError(response), Toast.LENGTH_LONG).show();
                }
            }
            @Override
            public void onFailure(Call<Propietario> call, Throwable t) {
                Toast.makeText(getApplication(), HandlerErrores.manejarOnFailure(t), Toast.LENGTH_LONG).show();
            }
        });
    }

}