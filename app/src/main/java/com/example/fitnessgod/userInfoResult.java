package com.example.fitnessgod;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class userInfoResult extends AppCompatActivity {

    private ListView listaDatos;
    private ArrayList<usuarios> userData = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_info_result);
        listaDatos = findViewById(R.id.listaDatos);
        llenarLista();
    }

    public void llenarLista(){
        myOpenHelper db2 = new myOpenHelper(this);
        if(db2 != null){
            SQLiteDatabase bh = db2.getReadableDatabase();
            Cursor c = bh.rawQuery("SELECT * FROM users2", null);
            if(c.moveToFirst()){
                do{
                    userData.add(new usuarios(c.getInt(0), c.getString(1), c.getString(2), c.getInt(3), c.getInt(4),
                            c.getInt(5), c.getString(6), c.getInt(7)));
                }while(c.moveToNext());
            }else{
                Toast.makeText(this, "No existen registros en la base de datos", Toast.LENGTH_SHORT).show();
            }
        }else{
            Toast.makeText(this, "Error al conectar con la base de datos", Toast.LENGTH_SHORT).show();
        }
        String[] datosUsers = new String[userData.size()];

        for(int i=0 ; i<datosUsers.length ; i++){
            datosUsers[i] = " Genero: "+userData.get(i).getGender() +"\n Fecha Nacimiento: "+userData.get(i).getBirthDate()+"\n Altura: "+userData.get(i).getHeight()+" cm\n Peso Inicial: "+
                    userData.get(i).getInitWeight()+" Kg\n Peso Final: "+userData.get(i).getFinalWeight()+" Kg\n Fecha de Inicio: "+userData.get(i).getRegisterDate();
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, datosUsers);
        listaDatos.setAdapter(adapter);
    }

}
