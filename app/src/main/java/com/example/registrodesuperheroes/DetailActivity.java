package com.example.registrodesuperheroes;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import com.example.registrodesuperheroes.databinding.ActivityDetailBinding;

public class DetailActivity extends AppCompatActivity {

    public static final String SUPERHERO_KEY = "superhero";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityDetailBinding binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // transporta los datos con parcelable
        Bundle extras = getIntent().getExtras();
        Superhero superhero = extras.getParcelable(SUPERHERO_KEY);

        binding.setSuperhero(superhero); // para completar automaticamente TextView

        //  Lógica para mostrar la imagen
        byte[] image = superhero.getImage();
        if (image != null && image.length > 0) {
            // Convertir el array de bytes de nuevo a un Bitmap
            Bitmap bitmap = BitmapFactory.decodeByteArray(image, 0, image.length);
            // Mostrar el bitmap en el ImageView
            binding.imageView.setImageBitmap(bitmap);
        } else {
            // imagen por defecto si no hay foto
            binding.imageView.setImageResource(R.drawable.camera_icon);
        }
    }
}
