package com.example.restapiucenm;

import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.restapiucenm.config.RestApiMethods;

import org.json.JSONObject;

public class ActivityUpdate extends AppCompatActivity {

    EditText etNombres, etApellidos, etDireccion, etTelefono;
    Button btnActualizar;
    String idPersona;
    RequestQueue queue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update);

        etNombres = findViewById(R.id.etNombres);
        etApellidos = findViewById(R.id.etApellidos);
        etDireccion = findViewById(R.id.etDireccion);
        etTelefono = findViewById(R.id.etTelefono);
        btnActualizar = findViewById(R.id.btnActualizar);

        queue = Volley.newRequestQueue(this);


        Intent intent = getIntent();
        idPersona = intent.getStringExtra("id");
        etNombres.setText(intent.getStringExtra("nombres"));
        etApellidos.setText(intent.getStringExtra("apellidos"));
        etDireccion.setText(intent.getStringExtra("direccion"));
        etTelefono.setText(intent.getStringExtra("telefono"));

        btnActualizar.setOnClickListener(v -> actualizarPersona());
    }

    private void actualizarPersona() {
        try {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("id", idPersona);
            jsonObject.put("nombres", etNombres.getText().toString());
            jsonObject.put("apellidos", etApellidos.getText().toString());
            jsonObject.put("direccion", etDireccion.getText().toString());
            jsonObject.put("telefono", etTelefono.getText().toString());
            jsonObject.put("foto", ""); // opcional si no manejas foto ahora

            JsonObjectRequest request = new JsonObjectRequest(
                    Request.Method.POST, // usamos POST por compatibilidad
                    RestApiMethods.EndpointUpdatePerson,
                    jsonObject,
                    response -> {
                        try {
                            boolean success = response.getBoolean("issuccess");
                            String message = response.getString("message");
                            Toast.makeText(getApplicationContext(), message, Toast.LENGTH_SHORT).show();

                            if (success) {
                                finish(); // cerrar activity al actualizar
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    },
                    error -> Toast.makeText(getApplicationContext(), "Error al actualizar: " + error.getMessage(), Toast.LENGTH_SHORT).show()
            );

            queue.add(request);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

