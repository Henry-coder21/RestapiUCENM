package com.example.restapiucenm;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.restapiucenm.config.Personas;
import com.example.restapiucenm.config.RestApiMethods;

import org.json.JSONObject;

import java.util.List;

public class PersonAdapter extends RecyclerView.Adapter<PersonAdapter.ViewHolder> {

    private Context context;
    private List<Personas> listaPersonas;
    private RequestQueue queue;

    public PersonAdapter(Context context, List<Personas> listaPersonas) {
        this.context = context;
        this.listaPersonas = listaPersonas;
        this.queue = Volley.newRequestQueue(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_person, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Personas persona = listaPersonas.get(position);
        holder.tvNombre.setText(persona.getNombres() + " " + persona.getApellidos());
        holder.tvTelefono.setText(persona.getTelefono());

        holder.btnEliminar.setOnClickListener(v -> {
            int idPersona = Integer.parseInt(persona.getId());
            eliminarPersona(idPersona, holder.getAdapterPosition());
        });

        holder.btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(context, ActivityUpdate.class);
            intent.putExtra("id", persona.getId());
            intent.putExtra("nombres", persona.getNombres());
            intent.putExtra("apellidos", persona.getApellidos());
            intent.putExtra("direccion", persona.getDireccion());
            intent.putExtra("telefono", persona.getTelefono());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return listaPersonas.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvTelefono;
        Button btnEliminar, btnEditar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.txtNombre);
            tvTelefono = itemView.findViewById(R.id.txtTelefono);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
            btnEditar = itemView.findViewById(R.id.btnEditar);
        }
    }

    private void eliminarPersona(int id, int position) {
        try {
            JSONObject jsonBody = new JSONObject();
            jsonBody.put("id", id);

            JsonObjectRequest request = new JsonObjectRequest(
                    Request.Method.POST, // usando POST para compatibilidad
                    RestApiMethods.EndpointDeletePerson,
                    jsonBody,
                    response -> {
                        Toast.makeText(context, "Eliminado correctamente", Toast.LENGTH_SHORT).show();
                        listaPersonas.remove(position);
                        notifyItemRemoved(position);
                    },
                    error -> Toast.makeText(context, "Error al eliminar: " + error.getMessage(), Toast.LENGTH_SHORT).show()
            );

            queue.add(request);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}









