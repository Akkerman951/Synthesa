package com.example.threescreenstaskbymark;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import com.google.android.material.checkbox.MaterialCheckBox;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatActivity;

import com.example.threescreenstaskbymark.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {
    private ActivityLoginBinding binding;
    private MaterialCheckBox cbRememberMe;

    // constants and field
    private static final String PREFS_NAME = "login_prefs";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_PASSWORD = "password";
    private static final String KEY_REMEMBER = "remember_me";

    private SharedPreferences prefs;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        String registeredUser = getIntent().getStringExtra("username");
        String registeredPass = getIntent().getStringExtra("password");

        binding.cbRememberMe.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String status = cbRememberMe.isChecked() ? "checked" : "not checked";
            Toast.makeText(this, status, Toast.LENGTH_SHORT).show();
        });


        binding.btnLogin.setOnClickListener(v -> {
            String email = binding.etEmail.getText().toString().trim();
            String password = binding.etPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Error: the field is empty!", Toast.LENGTH_SHORT).show();
            }

            else if (registeredUser != null && email.equals(registeredUser) && password.equals(registeredPass)) {
                Toast.makeText(this, "Success! You successfully logged in!", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }

            else {
                Toast.makeText(this, "Error: Incorrect username or password!", Toast.LENGTH_SHORT).show();
            }
        });

        binding.tvRegisterLink.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }
    private void saveCredentials(String email, String password) {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_EMAIL, email);
        editor.putString(KEY_PASSWORD, password);
        editor.putBoolean(KEY_REMEMBER, true);
        editor.apply();
        if (cbRememberMe.isChecked()) {
            saveCredentials(email, password);
        }
    }

}