package com.example.pertemuan12copras.activity;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pertemuan12copras.R;

public class ResultActivity extends AppCompatActivity {

    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvResult = this.<TextView>findViewById(R.id.tvResult);

        // Ambil data dari intent
        String hasilRanking = getIntent().getStringExtra("hasil");

        // Tampilkan
        tvResult.setText(hasilRanking != null ? hasilRanking : "No result available.");
    }
}
