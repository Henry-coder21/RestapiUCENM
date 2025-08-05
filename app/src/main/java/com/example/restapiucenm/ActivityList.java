package com.example.restapiucenm;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.example.restapiucenm.config.Personas;
import com.example.restapiucenm.config.RestApiMethods;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ActivityList extends AppCompatActivity {

    RecyclerView recyclerView;
    PersonAdapter adapter;
    List<Personas> listaPersonas;
    RequestQueue queue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list);

        recyclerView = findViewById(R.id.recyclerViewPersonas);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        listaPersonas = new ArrayList<>();
        queue = Volley.newRequestQueue(this);

        adapter = new PersonAdapter(this, listaPersonas);
        recyclerView.setAdapter(adapter);

        cargarPersonas();
    }

    private void cargarPersonas() {
        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET,
                RestApiMethods.EndpointGetPersons, null,
                this::parsePersonas,
                error -> Toast.makeText(getApplicationContext(),
                        "Error al cargar: " + error.getMessage(),
                        Toast.LENGTH_SHORT).show());

        queue.add(request);
    }

    private void parsePersonas(JSONArray array) {
        try {
            listaPersonas.clear();
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                Personas p = new Personas();

                // Asegurar que los campos existen en el JSON
                p.setId(obj.optString("id", ""));
                p.setNombres(obj.optString("nombres", ""));
                p.setApellidos(obj.optString("apellidos", ""));
                p.setTelefono(obj.optString("telefono", ""));

                listaPersonas.add(p);
            }
            adapter.notifyDataSetChanged();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error al procesar datos", Toast.LENGTH_SHORT).show();
        }
    }
}




