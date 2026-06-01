package com.example.trabajopracticoinmobiliaria.ui.inmueblesagregar;

import static android.app.Activity.RESULT_OK;

import android.app.Application;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.trabajopracticoinmobiliaria.modelo.HandlerErrores;
import com.example.trabajopracticoinmobiliaria.modelo.Inmueble;
import com.example.trabajopracticoinmobiliaria.request.ApiClient;
import com.google.gson.Gson;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InmueblesAgregarViewModel extends AndroidViewModel {
    private MutableLiveData<Uri> mUri;
    public InmueblesAgregarViewModel(@NonNull Application application) {
        super(application);
    }
    public void recibirFoto(Uri uri) {
        if (uri!=null) {
            mUri.setValue(uri);
        }
    }
    public LiveData<Uri> getmUri() {
        if(mUri==null){
            mUri = new MutableLiveData<>();
        }
        return mUri;
    }
    public void cargarInmueble(String direccion,String uso,String tipo,
                               String ambientes,String superficie,String valor){
        try {
            if(!direccion.isEmpty()&&!uso.isEmpty()&&!tipo.isEmpty()&&!ambientes.isEmpty()
                    &&!superficie.isEmpty()&&!valor.isEmpty()){
                int iAmbientes = Integer.parseInt(ambientes);
                int iSuperficie = Integer.parseInt(superficie);
                double dValor = Double.parseDouble(valor);
                if(iAmbientes<=0 || iSuperficie<=0 || dValor<=0){
                    Toast.makeText(getApplication(), "Superficie,ambientes y valor deben ser mayor a 0", Toast.LENGTH_LONG).show();
                    return;
                }
                byte[] imagen = transformarImagen();
                if (imagen.length==0){
                    return;
                }
                Inmueble i = new Inmueble();
                i.setDireccion(direccion);
                i.setUso(uso);
                i.setTipo(tipo);
                i.setAmbientes(iAmbientes);
                i.setSuperficie(iSuperficie);
                i.setValor(dValor);

                String inmuebleJson = new Gson().toJson(i);
                RequestBody inmuebleBody = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), inmuebleJson);
                RequestBody requestFile = RequestBody.create(MediaType.parse("image/jpeg"), imagen);
                MultipartBody.Part imagenPart = MultipartBody.Part.createFormData("imagen", "imagen.jpg", requestFile);
                ApiClient.ServicioInmobiliaria si = ApiClient.getServicio();
                Call<Inmueble> call = si.cargarInmueble(ApiClient.getToken(getApplication()),imagenPart,inmuebleBody);
                call.enqueue(new Callback<>() {
                    @Override
                    public void onResponse(Call<Inmueble> call, Response<Inmueble> response) {
                        if (response.isSuccessful()){
                            Toast.makeText(getApplication(), "Inmueble guardado correctamente", Toast.LENGTH_LONG).show();
                        } else {
                            Toast.makeText(getApplication(), HandlerErrores.manejarError(response), Toast.LENGTH_LONG).show();
                        }
                    }
                    @Override
                    public void onFailure(Call<Inmueble> call, Throwable t) {
                        Toast.makeText(getApplication(), HandlerErrores.manejarOnFailure(t), Toast.LENGTH_LONG).show();
                    }
                });
            } else {
                Toast.makeText(getApplication(), "Debe llenar todos los campos.", Toast.LENGTH_LONG).show();
            }
        } catch (NumberFormatException e){
            Toast.makeText(getApplication(), "Superficie,ambientes y valor deben ser numericos", Toast.LENGTH_LONG).show();
        }
    }
    private byte[] transformarImagen(){
        Uri uri = mUri.getValue();
        if(uri==null){
            Toast.makeText(getApplication(), "Seleccione una imagen.", Toast.LENGTH_LONG).show();
            return new byte[]{};
        }
        try (InputStream inputStream = getApplication().getContentResolver().openInputStream(uri)){
            Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            Toast.makeText(getApplication(),"Error al leer la imagen.", Toast.LENGTH_LONG).show();
            return new byte[0];
        }
    }
}