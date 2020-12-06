package com.example.fitnessgod;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    private Button thanos;
    private Context context = this;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        thanos = findViewById(R.id.thanosBtn);
        Button boton = (Button) findViewById(R.id.bPlay);
        boton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (v.getContext(), userData.class);
                startActivityForResult(intent, 0);
            }
        });
        thanos.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        myOpenHelper bd = new myOpenHelper(context);
                        SQLiteDatabase sql = bd.getWritableDatabase();
                        sql.execSQL("DELETE FROM users");
                        Toast.makeText(context, "Hola puto estoy vivo", Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }


}
