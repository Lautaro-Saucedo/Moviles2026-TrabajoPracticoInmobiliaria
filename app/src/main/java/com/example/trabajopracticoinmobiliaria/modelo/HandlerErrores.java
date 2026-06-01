package com.example.trabajopracticoinmobiliaria.modelo;

import android.util.Log;

import java.io.IOException;

import retrofit2.Response;

public class HandlerErrores {

    public static String manejarError(Response<?> response){
        Log.e("API", "Codigo: " + response.code());
        Log.e("API", "Mensaje: " + response.message());
        try {
            if (response.errorBody() != null) {
                Log.e("API", response.errorBody().string());
            }
        } catch (IOException e) {
            Log.e("API", "No se pudo leer errorBody", e);
        }
        return obtenerMensajeError(response.code());
    }

    public static String manejarOnFailure(Throwable t){
        Log.e("API", "onFailure", t);
        if (t instanceof IOException) {
            return "Sin conexión a internet";
        } else {
            return "Error inesperado";
        }
    }
    private static String obtenerMensajeError(int codigo) {
        switch (codigo) {
            case 400:
                return "Datos inválidos";
            case 401:
                return "Sesión expirada";
            case 403:
                return "No tiene permisos";
            case 404:
                return "Recurso no encontrado";
            case 500:
                return "Error interno del servidor";
            default:
                return "Error (" + codigo + ")";
        }
    }
}
