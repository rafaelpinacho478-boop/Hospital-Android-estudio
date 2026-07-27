package com.example.hospital;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hospital.vista.LoginActivity;

// Pantalla de arranque: solo redirige al Login.
// No tiene layout propio porque no se alcanza a ver (transición inmediata).
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        startActivity(new Intent(MainActivity.this, LoginActivity.class));
        finish();
    }
}
