package com.example.registrodesuperheroes;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.registrodesuperheroes.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {

    // esta es la referencia para acceder a las vistas del layout sin findViewById.
    private ActivityLoginBinding binding;
    private DbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DbHelper(this);

        binding.loginButton.setOnClickListener(v -> {
            String email = binding.emailEdit.getText().toString();
            String password = binding.passwordEdit.getText().toString();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(LoginActivity.this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            if (dbHelper.validarUsuario(email, password)) {
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(LoginActivity.this, "Email o contraseña incorrectos", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
