package com.example.pertemuan12copras.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pertemuan12copras.R;
import com.example.pertemuan12copras.copras.COPRAS;
import com.example.pertemuan12copras.database.DBHelper;
import com.example.pertemuan12copras.model.Alternatif;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {
    DBHelper dbHelper;
    ListView listView;
    Button btnTambah, btnHitung;
    TextView tvHasil;

    ArrayAdapter<String> adapter;
    ArrayList<String> listNama = new ArrayList<>();
    ArrayList<Integer> listID = new ArrayList<>();

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DBHelper(this);
        listView = findViewById(R.id.listView);
        btnTambah = findViewById(R.id.btnTambah);
        btnHitung = findViewById(R.id.btnHitung);
        tvHasil = findViewById(R.id.tvHasil);

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, listNama);
        listView.setAdapter(adapter);

        btnTambah.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, FormActivity.class);
            startActivity(i);
        });

        listView.setOnItemClickListener((adapterView,
                                         view, position, l) -> {
            Intent i = new Intent(MainActivity.this, FormActivity.class);
            i.putExtra("id", listID.get(position));
            startActivity(i);
        });

        listView.setOnItemLongClickListener((adapterView,
                                             view, position, l) -> {
            dbHelper.delete(listID.get(position));
            Toast.makeText(MainActivity.this, "Data dihapus", Toast.LENGTH_SHORT).show();
                    loadList();
            return true;
        });
        btnHitung.setOnClickListener(v -> {
            List<Alternatif> data = getDataAlternatif();
            if (data.isEmpty()) {
                Toast.makeText(MainActivity.this, "Data kosong!", Toast.LENGTH_SHORT).show();
                return;
            }

            double[] bobot = {0.1, 0.1, 0.1, 0.1, 0.1, 0.1, 0.2, 0.2};
            boolean[] isBenefit = {true, true, true, true, false, true, false, true};
            Map<String, Double> hasilHitung = COPRAS.hitungCOPRAS(data, bobot, isBenefit);

            StringBuilder builder = new StringBuilder();
            hasilHitung.entrySet().stream()
                    .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                    .forEach(entry -> builder.append(entry.getKey())
                            .append(": ")
                            .append(String.format("%.4f", entry.getValue()))
                            .append("\n"));

            // Ganti TextView dengan kirim ke ResultActivity
            Intent i = new Intent(MainActivity.this, ResultActivity.class);
            i.putExtra("hasil", builder.toString());
            startActivity(i);
        });

        loadList();
    }

    private void loadList() {
        listNama.clear();
        listID.clear();
        Cursor cursor = dbHelper.getAll();
        while (cursor.moveToNext()) {
            listNama.add(cursor.getString(1));
            listID.add(cursor.getInt(0));
        }
        adapter.notifyDataSetChanged();
    }

    private List<Alternatif> getDataAlternatif() {
        List<Alternatif> list = new ArrayList<>();
        Cursor cursor = dbHelper.getAll();
        while (cursor.moveToNext()) {
            double[] kriteria = new double[8];
            for (int i = 0; i < 8; i++) {
                kriteria[i] = cursor.getDouble(i + 2);
            }
            list.add(new Alternatif(cursor.getInt(0),
                    cursor.getString(1), kriteria));
        }
        return list;
    }
}