package com.example.registrodesuperheroes;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SuperheroAdapter extends RecyclerView.Adapter<SuperheroAdapter.SuperheroViewHolder> {

    private List<Superhero> superheroList;
    private Context context;

    public SuperheroAdapter(List<Superhero> superheroList) {
        this.superheroList = superheroList;
    }

    @NonNull
    @Override
    public SuperheroViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View itemView = LayoutInflater.from(context).inflate(R.layout.list_item_superhero, parent, false);
        return new SuperheroViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull SuperheroViewHolder holder, int position) {
        Superhero superhero = superheroList.get(position);
        holder.nameTextView.setText(superhero.getName());
        holder.alterEgoTextView.setText(superhero.getAlterEgo());

        // --- Evento de clic corto para ver detalles ---
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra(DetailActivity.SUPERHERO_KEY, superhero);
            context.startActivity(intent);
        });

        // --- Evento de clic largo para eliminar ---
        holder.itemView.setOnLongClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Eliminar Superhéroe")
                    .setMessage("¿Estás seguro de que quieres eliminar a " + superhero.getName() + "?")
                    .setPositiveButton("Sí, eliminar", (dialog, which) -> {
                        deleteSuperhero(superhero, holder.getAdapterPosition());
                    })
                    .setNegativeButton("No", null)
                    .show();
            return true; // Indica que el evento ha sido consumido
        });
    }

    private void deleteSuperhero(Superhero superhero, int position) {
        DbHelper dbHelper = new DbHelper(context);
        boolean success = dbHelper.deleteSuperhero(superhero.getName());

        if (success) {
            superheroList.remove(position);
            notifyItemRemoved(position);
            Toast.makeText(context, "Superhéroe eliminado", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(context, "Error al eliminar el superhéroe", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public int getItemCount() {
        return superheroList.size();
    }

    static class SuperheroViewHolder extends RecyclerView.ViewHolder {
        TextView nameTextView;
        TextView alterEgoTextView;

        public SuperheroViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.superhero_name_text);
            alterEgoTextView = itemView.findViewById(R.id.alter_ego_text);
        }
    }
}
