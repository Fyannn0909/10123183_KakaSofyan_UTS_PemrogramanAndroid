package com.example.myappdata;  // ✅ Sesuaikan dengan folder fisik

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin, btnCancel;
    private SharedPreferences prefs;
    private static final String PREF_NAME = "MyDataAppPrefs";
    private static final String KEY_LOGGED_IN = "isLoggedIn";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Inisialisasi SharedPreferences
        prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        // Cek apakah sudah login sebelumnya
        if (prefs.getBoolean(KEY_LOGGED_IN, false)) {
            startActivity(new Intent(LoginActivity.this, DashboardActivity.class));
            finish();
            return;
        }

        // Inisialisasi View
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnCancel = findViewById(R.id.btnCancel);

        // Set OnClickListener untuk tombol Login
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performLogin();
            }
        });

        // Set OnClickListener untuk tombol Cancel
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etUsername.setText("");
                etPassword.setText("");
                etUsername.requestFocus();
            }
        });
    }

    private void performLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Debug log
        Log.d("LOGIN_DEBUG", "User: [" + username + "] Pass: [" + password + "]");

        // Validasi kosong
        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
            Toast.makeText(LoginActivity.this,
                    "Error: Username & Password tidak boleh kosong",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Verifikasi hardcode (Sesuai soal: admin & admin123)
        if (username.equals("admin") && password.equals("admin123")) {
            // Simpan status login
            SharedPreferences.Editor editor = prefs.edit();
            editor.putBoolean(KEY_LOGGED_IN, true);
            editor.apply();

            // Pindah ke Dashboard
            Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(LoginActivity.this,
                    "Error: Username atau Password salah",
                    Toast.LENGTH_SHORT).show();
        }
    }
}