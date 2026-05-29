package com.example.trabajopracticoinmobiliaria.ui.inmueblesdetalle;

import android.app.Application;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.trabajopracticoinmobiliaria.R;
import com.example.trabajopracticoinmobiliaria.modelo.Inmueble;
import com.example.trabajopracticoinmobiliaria.request.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InmueblesDetalleViewModel extends AndroidViewModel {

    private MutableLiveData<Inmueble> mInmueble;

    private MutableLiveData<EstadoDisponibilidad> mDisponible;
    public InmueblesDetalleViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Inmueble> getInmueble(){
        if(mInmueble==null){
            mInmueble = new MutableLiveData<>();
        }
        return mInmueble;
    }

    public LiveData<EstadoDisponibilidad> getDisponible(){
        if(mDisponible==null){
            mDisponible = new MutableLiveData<>();
        }
        return mDisponible;
    }

    public void recuperarInmueble(Bundle b){
        Inmueble i = (Inmueble) b.getSerializable("inmueble");
        mInmueble.setValue(i);
        setDisponible(i.getDisponible());
    }
    public void setDisponible(boolean disponible){
        EstadoDisponibilidad ed;
        if(disponible){
            ed = new EstadoDisponibilidad(
                    "Disponible",
                    R.drawable.bg_disponible,
                    R.drawable.outline_check_circle_24
            );
        } else {
            ed = new EstadoDisponibilidad(
                    "No Disponible",
                    R.drawable.bg_no_disponible,
                    R.drawable.outline_cancel_24
            );
        }
        mDisponible.setValue(ed);
    }

    public void cambiarDisponibilidad(){
        Inmueble i = mInmueble.getValue();
        i.setDisponible(!i.getDisponible());
        ApiClient.ServicioInmobiliaria si = ApiClient.getServicio();
        Call<Inmueble> call = si.cambiarDisponibilidad(ApiClient.getToken(getApplication()),i);
        call.enqueue(new Callback<Inmueble>() {
            @Override
            public void onResponse(Call<Inmueble> call, Response<Inmueble> response) {
                if (response.isSuccessful()){
                    mInmueble.postValue(response.body());
                    setDisponible(response.body().getDisponible());
                } else {
                    Log.d("ERROR", "codigo: " + response.code());
                    Log.d("ERROR", "mensaje: " + response.message());
                    Log.d("ERROR", "body: " + response.errorBody().toString());
                }
            }

            @Override
            public void onFailure(Call<Inmueble> call, Throwable t) {
                Log.d("onFailure", "onFailure: ");
            }
        });
    }

    public class EstadoDisponibilidad{
        public final String texto;
        public final int fondo;
        public final int icono;
        EstadoDisponibilidad(String texto, int fondo, int icono) {
            this.texto =texto;
            this.fondo=fondo;
            this.icono=icono;
        }
        public String getTexto() {
            return texto;
        }
        public int getFondo() {
            return fondo;
        }
        public int getIcono() {
            return icono;
        }
    }
}