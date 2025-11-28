package com.example.registrodesuperheroes;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.registrodesuperheroes.databinding.ActivityMainBinding;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private DbHelper dbHelper;
    private SuperheroAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DbHelper(this);

        // Configurar RecyclerView
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Configurar el botón flotante para abrir AddSuperheroActivity
        binding.fab.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddSuperheroActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Cargar/Recargar los superhéroes cada vez que la actividad se vuelve visible
        loadSuperheroes();
    }

    private void loadSuperheroes() {
        List<Superhero> superheroList = dbHelper.getAllSuperheroes();
        adapter = new SuperheroAdapter(superheroList);
        binding.recyclerView.setAdapter(adapter);
    }
}
