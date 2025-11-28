package com.example.registrodesuperheroes;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.registrodesuperheroes.databinding.ActivityAddSuperheroBinding;

import java.io.ByteArrayOutputStream;

public class AddSuperheroActivity extends AppCompatActivity {

    //accede a los elementos xml sin usar findViewById
    private ActivityAddSuperheroBinding binding;
    private Bitmap takenPhotoBitmap = null; // para guardar la foto

    // lanzar el intent para captura
    private final ActivityResultLauncher<Intent> cameraLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK) {
                    Intent data = result.getData();
                    if (data != null && data.getExtras() != null) {
                        takenPhotoBitmap = (Bitmap) data.getExtras().get("data");
                        if (takenPhotoBitmap != null) {
                            binding.heroImage.setImageBitmap(takenPhotoBitmap);
                        }
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddSuperheroBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.saveButton.setOnClickListener(v -> {
            String superheroName = binding.heroNameEdit.getText().toString();
            String alterEgo = binding.heroAlterEgoEdit.getText().toString();
            String bio = binding.bioEdit.getText().toString();
            float rating = binding.powerBar.getRating();

            if(superheroName.isEmpty() || alterEgo.isEmpty() || bio.isEmpty()){
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // Convertir el bitmap a un array de bytes
            byte[] image = null;
            if (takenPhotoBitmap != null) {
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                takenPhotoBitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
                image = stream.toByteArray();
            }

            saveSuperheroToDatabase(superheroName, alterEgo, bio, rating, image);
            finish();
        });

        binding.heroImage.setOnClickListener(v -> {
            openCamara();
        });
    }

    private void saveSuperheroToDatabase(String name, String alterEgo, String bio, float power, byte[] image) {
        DbHelper dbHelper = new DbHelper(this);
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(DbHelper.SuperheroEntry.COLUMN_NAME, name);
        values.put(DbHelper.SuperheroEntry.COLUMN_ALTER_EGO, alterEgo);
        values.put(DbHelper.SuperheroEntry.COLUMN_BIO, bio);
        values.put(DbHelper.SuperheroEntry.COLUMN_POWER, power);
        if (image != null) {
            values.put(DbHelper.SuperheroEntry.COLUMN_IMAGE, image);
        }

        long newRowId = db.insert(DbHelper.SuperheroEntry.TABLE_NAME, null, values);

        if (newRowId != -1) {
            Toast.makeText(this, "Superhero saved with ID: " + newRowId, Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Error saving a superhero", Toast.LENGTH_SHORT).show();
        }

        db.close();
    }

    private void openCamara() {
        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        cameraLauncher.launch(cameraIntent);
    }
}
