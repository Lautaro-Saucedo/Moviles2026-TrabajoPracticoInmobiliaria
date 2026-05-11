package com.example.trabajopracticoinmobiliaria;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.trabajopracticoinmobiliaria.databinding.ActivityLoginBinding;
import com.example.trabajopracticoinmobiliaria.request.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {
    private ActivityLoginBinding b;
    private LoginActivityViewModel vm;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        vm = ViewModelProvider.AndroidViewModelFactory.getInstance(getApplication()).create(LoginActivityViewModel.class);
        b = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        //saltearLogeo();
        b.btLogin.setOnClickListener(view->{
            vm.loguear(b.etEmail.getText().toString(),b.etClave.getText().toString());
        });
    }
    //para agilizar pruebas, token puede expirar
    private void saltearLogeo(){
        if(ApiClient.getToken(this)!=null){
            Intent i = new Intent(this,MainActivity.class);
            startActivity(i);
        }
    }
}