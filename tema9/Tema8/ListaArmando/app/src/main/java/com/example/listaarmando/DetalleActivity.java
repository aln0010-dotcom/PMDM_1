package com.example.listaarmando;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;

import org.json.JSONException;
import org.json.JSONObject;

public class DetalleActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "id";
    private static final String TAG = "DetalleActivity";
    private static final String URL_API = "http://10.0.2.2/api/";

    private RequestQueue cola;
    private ImageView ivImagen;
    private TextView tvTitulo;
    private TextView tvPlataforma;
    private TextView tvMensaje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ivImagen = findViewById(R.id.ivImagen);
        tvTitulo = findViewById(R.id.tvTitulo);
        tvPlataforma = findViewById(R.id.tvPlataforma);
        tvMensaje = findViewById(R.id.tvMensaje);

        cola = Volley.newRequestQueue(this);

        int id = getIntent().getIntExtra(EXTRA_ID, -1);
        cargarDetalle(id);
    }

    private void cargarDetalle(int id) {
        // GET: el parámetro va en la URL → ver.php?id=3
        String url = Uri.parse(URL_API + "ver.php").buildUpon()
                .appendQueryParameter("id", String.valueOf(id))
                .build().toString();

        JsonObjectRequest peticion = new JsonObjectRequest(
                Request.Method.GET, url, null,
                respuesta -> mostrarDetalle(respuesta),
                error -> {
                    Log.e(TAG, "Error al pedir " + url, error);
                    tvMensaje.setText(mensajeDeError(error));
                    tvMensaje.setVisibility(View.VISIBLE);
                });

        cola.add(peticion);
    }

    // Traduce el código HTTP de la respuesta a un mensaje para el usuario
    private String mensajeDeError(VolleyError error) {
        if (error.networkResponse == null) {
            // Sin respuesta: Apache parado, sin red...
            return getString(R.string.error_conexion);
        }
        int codigo = error.networkResponse.statusCode; // el que puso PHP con http_response_code(...)
        if (codigo == 404) {
            return getString(R.string.error_404);
        }
        return getString(R.string.error_conexion);
    }

    private void mostrarDetalle(JSONObject objeto) {
        try {
            String titulo = objeto.getString("titulo");
            tvTitulo.setText(titulo);
            tvPlataforma.setText(objeto.getString("plataforma"));
            Glide.with(this).load(objeto.getString("imagen")).into(ivImagen);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(titulo);
            }
        } catch (JSONException e) {
            Log.e(TAG, "JSON inesperado", e);
            tvMensaje.setText(R.string.error_json);
            tvMensaje.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
