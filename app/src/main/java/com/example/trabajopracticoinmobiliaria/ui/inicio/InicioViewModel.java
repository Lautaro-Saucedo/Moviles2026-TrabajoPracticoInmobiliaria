package com.example.trabajopracticoinmobiliaria.ui.inicio;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class InicioViewModel extends AndroidViewModel {
    private MutableLiveData<MapaActual> mapa;
    public InicioViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<MapaActual> getMapa(){
        if (mapa==null){
            mapa = new MutableLiveData<>();
        }
        return mapa;
    }
    public class MapaActual implements OnMapReadyCallback {
        private LatLng ulp = new LatLng(-33.150720,-66.306864);
        @Override
        public void onMapReady(@NonNull GoogleMap googleMap) {
            googleMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
            googleMap.addMarker(new MarkerOptions().position(ulp).title("Inmobiliaria La Punta"));
            CameraUpdate cu = CameraUpdateFactory.newCameraPosition(CameraPosition.builder()
                    .target(ulp)
                    .tilt(30)
                    .bearing(0)
                    .zoom(13)
                    .build()
            );
            googleMap.animateCamera(cu);
        }
    }
    public void cargarMapa(){
        mapa.setValue(new MapaActual());
    }
}