package com.example.listaarmando;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.progressindicator.CircularProgressIndicator;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";
    private static final String URL_LISTAR = "http://10.0.2.2/api/listar.php";

    private RequestQueue cola;
    private RecyclerView rvLista;
    private ArrayList<Videojuego> videojuegos;
    private AdaptadorVideojuegos adaptador;
    private CircularProgressIndicator piCargando;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvLista = findViewById(R.id.rvLista);
        rvLista.setLayoutManager(new LinearLayoutManager(this));
        rvLista.addItemDecoration(
                new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));

        videojuegos = new ArrayList<>();
        adaptador = new AdaptadorVideojuegos(videojuegos);
        rvLista.setAdapter(adaptador);

        piCargando = findViewById(R.id.piCargando);

        cola = Volley.newRequestQueue(this);
        cargarVideojuegos();
    }

    private void cargarVideojuegos() {
        JsonArrayRequest peticion = new JsonArrayRequest(
                Request.Method.GET, URL_LISTAR, null,
                respuesta -> {
                    piCargando.setVisibility(View.GONE);
                    rellenarLista(respuesta);
                },
                error -> {
                    piCargando.setVisibility(View.GONE); // también si falla
                    Log.e(TAG, "Error al pedir " + URL_LISTAR, error);
                    Toast.makeText(this, R.string.error_conexion, Toast.LENGTH_LONG).show();
                });

        piCargando.setVisibility(View.VISIBLE); // justo antes de cola.add
        cola.add(peticion);
    }

    private void rellenarLista(JSONArray array) {
        videojuegos.clear();
        try {
            for (int i = 0; i < array.length(); i++) {
                JSONObject objeto = array.getJSONObject(i);
                videojuegos.add(new Videojuego(
                        objeto.getInt("id"),
                        objeto.getString("titulo"),
                        objeto.getString("plataforma"),
                        objeto.getString("imagen")));
            }
        } catch (JSONException e) {
            Log.e(TAG, "JSON inesperado", e);
            Toast.makeText(this, R.string.error_json, Toast.LENGTH_LONG).show();
        }
        adaptador.notifyDataSetChanged();
    }
}
