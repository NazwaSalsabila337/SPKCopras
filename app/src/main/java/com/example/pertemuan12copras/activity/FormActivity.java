package com.example.pertemuan12copras.activity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pertemuan12copras.R;
import com.example.pertemuan12copras.database.DBHelper;

public class FormActivity extends AppCompatActivity {

    EditText etNama;
    EditText[] etKriteria = new EditText[8];
    Button btnSimpan;
    DBHelper dbHelper;

    int id = -1;
    boolean isEdit = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        etNama = findViewById(R.id.etNama);
        etKriteria[0] = findViewById(R.id.etK1);
        etKriteria[1] = findViewById(R.id.etK2);
        etKriteria[2] = findViewById(R.id.etK3);
        etKriteria[3] = findViewById(R.id.etK4);
        etKriteria[4] = findViewById(R.id.etK5);
        etKriteria[5] = findViewById(R.id.etK6);
        etKriteria[6] = findViewById(R.id.etK7);
        etKriteria[7] = findViewById(R.id.etK8);
        btnSimpan = findViewById(R.id.btnSimpan);

        dbHelper = new DBHelper(this);

        Intent intent = getIntent();
        if (intent.hasExtra("id")) {
            isEdit = true;
            id = intent.getIntExtra("id", -1);
            loadData(id);
        }

        btnSimpan.setOnClickListener(v -> {
            String nama = etNama.getText().toString();
            double[] kriteria = new double[8];
            for (int i = 0; i < 8; i++) {
                kriteria[i] =
                        Double.parseDouble(etKriteria[i].getText().toString());
            }

            boolean result;
            if (isEdit) {
                result = dbHelper.update(id, nama,
                        kriteria);
                Toast.makeText(this, result ? "Data diperbarui" : "Gagal update", Toast.LENGTH_SHORT).show();
            } else {
                result = dbHelper.insert(nama, kriteria);
                Toast.makeText(this, result ? "Data ditambahkan" : "Gagal tambah", Toast.LENGTH_SHORT).show();
            }

            finish();
        });
    }
    private void loadData(int id) {
        Cursor cursor = dbHelper.getAll();
        while (cursor.moveToNext()) {
            if (cursor.getInt(0) == id) {
                etNama.setText(cursor.getString(1));
                for (int i = 0; i < 8; i++) {
                    etKriteria[i].setText(String.valueOf(cursor.getDouble(i +
                            2)));
                }
                break;
            }
        }
    }
}