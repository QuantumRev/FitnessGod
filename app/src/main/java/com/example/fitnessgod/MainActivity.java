package com.example.fitnessgod;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {
    private Button thanos;
    private Button userBd;
    private MyOpenHelper bd;
    private SQLiteDatabase sql;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        thanos = findViewById(R.id.thanosBtn);
        userBd = findViewById(R.id.btnBd);
        Button boton = (Button) findViewById(R.id.bPlay);

        bd = new MyOpenHelper(this);
        sql = bd.getWritableDatabase();

        boton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Cursor c = sql.rawQuery("SELECT * FROM users2", null);

                if(c.moveToFirst()){
                    Intent intent = new Intent (v.getContext(), Menu.class);
                    startActivityForResult(intent, 0);
                }else{
                    Intent intent = new Intent (v.getContext(), UserData.class);
                    startActivityForResult(intent, 0);
                }
            }
        });

        thanos.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        sql.execSQL("DELETE FROM users2");
                    }
                }
        );
        userBd.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent i = new Intent(v.getContext(),UserInfoResult.class);
                        startActivity(i);
                    }
                }
        );
    }


}
