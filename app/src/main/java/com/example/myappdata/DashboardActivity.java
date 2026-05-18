package com.example.myappdata;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {
    private EditText etNim, etNama, etProdi, etKelas, etAlamat, etEmail;
    private Button btnAddData, btnLogout;
    private ListView listViewData;
    private ArrayList<String> dataList;
    private ArrayAdapter<String> adapter;
    private SharedPreferences prefs;
    private static final String PREF_NAME = "MyDataAppPrefs";
    private static final String KEY_LOGGED_IN = "isLoggedIn";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        // Proteksi akses langsung tanpa login
        if (!prefs.getBoolean(KEY_LOGGED_IN, false)) {
            startActivity(new Intent(this, com.example.myappdata.LoginActivity.class));
            finish();
            return;
        }

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        etNim = findViewById(R.id.etNim);
        etNama = findViewById(R.id.etNama);
        etProdi = findViewById(R.id.etProdi);
        etKelas = findViewById(R.id.etKelas);
        etAlamat = findViewById(R.id.etAlamat);
        etEmail = findViewById(R.id.etEmail);
        btnAddData = findViewById(R.id.btnAddData);
        btnLogout = findViewById(R.id.btnLogout);
        listViewData = findViewById(R.id.listViewData);

        dataList = new ArrayList<>();
        // Adapter menghubungkan data dengan layout item_data.xml
        adapter = new ArrayAdapter<>(
                this,
                R.layout.item_data,      // ✅ Harus ada file item_data.xml
                R.id.tvDataItem,         // ✅ Harus ada id tvDataItem di item_data.xml
                dataList
        );
        listViewData.setAdapter(adapter);

        btnAddData.setOnClickListener(v -> addData());
        btnLogout.setOnClickListener(v -> logout());
    }

    private void addData() {
        String nim = etNim.getText().toString().trim();
        String nama = etNama.getText().toString().trim();
        String prodi = etProdi.getText().toString().trim();
        String kelas = etKelas.getText().toString().trim();
        String alamat = etAlamat.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (nim.isEmpty() || nama.isEmpty() || prodi.isEmpty() || kelas.isEmpty() || alamat.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Semua field wajib diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        String entry = "NIM: " + nim + "\nNama: " + nama + "\nProdi: " + prodi +
                "\nKelas: " + kelas + "\nAlamat: " + alamat + "\nEmail: " + email;

        dataList.add(entry);
        adapter.notifyDataSetChanged(); // Refresh ListView

        // Bersihkan form
        etNim.setText(""); etNama.setText(""); etProdi.setText("");
        etKelas.setText(""); etAlamat.setText(""); etEmail.setText("");
    }

    private void logout() {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean(KEY_LOGGED_IN, false);
        editor.apply();

        startActivity(new Intent(this, com.example.myappdata.LoginActivity.class));
        finish();
    }
}