package com.unipi.noteapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        EditText txtCatatan = findViewById(R.id.txtCatatan);
        Button btnTambahCatatan = findViewById(R.id.btnTambahCatatan);

        btnTambahCatatan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String catatanBaru = txtCatatan.getText().toString().trim();
                if (!catatanBaru.isEmpty()) {
                    Intent resultIntent = new Intent();
                    resultIntent.putExtra("CATATAN_BARU", catatanBaru);
                    setResult(RESULT_OK, resultIntent);
                    finish();
                }
            }
        });
    }
}