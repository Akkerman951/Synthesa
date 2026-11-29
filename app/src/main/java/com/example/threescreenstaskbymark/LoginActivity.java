package com.example.threescreenstaskbymark;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.threescreenstaskbymark.databinding.ActivityLoginBinding;
import com.google.android.material.snackbar.Snackbar;

public class LoginActivity extends AppCompatActivity {
    private ActivityLoginBinding binding;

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

        loadSavedCredentials();

        binding.cbRememberMe.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (!isChecked && prefs.getBoolean(KEY_REMEMBER, false)) {
                showForgetSnackbar();
            }
        });

        binding.btnLogin.setOnClickListener(v -> {
            String email = binding.etEmail.getText().toString().trim();
            String password = binding.etPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Error: the field is empty!", Toast.LENGTH_SHORT).show();
                return;
            }

            String savedUser = prefs.getString(KEY_EMAIL, null);
            String savedPass = prefs.getString(KEY_PASSWORD, null);

            boolean isValidRegister = (registeredUser != null && email.equals(registeredUser) && password.equals(registeredPass));
            boolean isValidSaved = (savedUser != null && email.equals(savedUser) && password.equals(savedPass));

            if (isValidRegister || isValidSaved) {
                Toast.makeText(this, "Success! You successfully logged in!", Toast.LENGTH_SHORT).show();

                if (binding.cbRememberMe.isChecked()) {
                    saveCredentials(email, password);
                } else {
                    clearCredentials();
                }

                Intent intent = new Intent(LoginActivity.this, DiscoverActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Error: Incorrect username or password!", Toast.LENGTH_SHORT).show();
            }
        });

        binding.tvRegisterLink.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    private void loadSavedCredentials() {
        boolean rememberMe = prefs.getBoolean(KEY_REMEMBER, false);
        if (rememberMe) {
            String savedUser = prefs.getString(KEY_EMAIL, "");
            String savedPass = prefs.getString(KEY_PASSWORD, "");
            binding.etEmail.setText(savedUser);
            binding.etPassword.setText(savedPass);
            binding.cbRememberMe.setChecked(true);
        }
    }

    private void saveCredentials(String email, String password) {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_EMAIL, email);
        editor.putString(KEY_PASSWORD, password);
        editor.putBoolean(KEY_REMEMBER, true);
        editor.apply();
    }

    private void clearCredentials() {
        prefs.edit().clear().apply();
    }

    private void showForgetSnackbar() {
        Snackbar snackbar = Snackbar.make(binding.cbRememberMe, "Forget saved login details?", Snackbar.LENGTH_LONG);

        snackbar.setAction("Yes, forget", new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearCredentials();
            }
        });

        snackbar.addCallback(new Snackbar.Callback() {
            @Override
            public void onDismissed(Snackbar sb, int event) {
                if (event != DISMISS_EVENT_ACTION) {
                    binding.cbRememberMe.setChecked(true);
                }
            }
        });

        snackbar.show();
    }
}