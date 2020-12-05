package com.example.fitnessgod;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;

public class menu extends AppCompatActivity {

    private myOpenHelper db;
    private TextView prueba;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        prueba = findViewById(R.id.tvPrueba);
        //Cursor c = db.getReadableDatabase().query();
        //prueba.setText();
    }

}
