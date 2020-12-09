package com.example.fitnessgod;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    private Button thanos;
    //private Context context = this;
    private myOpenHelper bd;
    private SQLiteDatabase sql;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        thanos = findViewById(R.id.thanosBtn);
        Button boton = (Button) findViewById(R.id.bPlay);
        
        bd = new myOpenHelper(this);
        sql = bd.getWritableDatabase();

        boton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Cursor c = sql.rawQuery("SELECT * FROM users", null);

                if(c.moveToFirst()){
                    Intent intent = new Intent (v.getContext(), menu.class);
                    startActivityForResult(intent, 0);
                }else{
                    Intent intent = new Intent (v.getContext(), userData.class);
                    startActivityForResult(intent, 0);
                }
            }
        });

        thanos.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        sql.execSQL("DELETE FROM users");
                        //Toast.makeText(context, "Hola puto estoy vivo", Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }


}
