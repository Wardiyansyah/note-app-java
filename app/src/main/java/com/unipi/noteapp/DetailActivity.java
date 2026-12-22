package com.unipi.noteapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        TextView detailTextView = findViewById(R.id.detailTextView);
        TextView dataCatatan = findViewById(R.id.dataCatatan);

        String item = getIntent().getStringExtra("ITEM");

        detailTextView.setText("Isi Catatan");
        dataCatatan.setText(item);
    }
}