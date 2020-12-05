package com.example.fitnessgod;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.Date;

public class myOpenHelper extends SQLiteOpenHelper {
    private static final String USERS_TABLE_CREATE = "CREATE TABLE users(_id INTEGER PRIMARY KEY AUTOINCREMENT, gender TEXT, birthDate TEXT, height INTEGER, initWeight INTEGER, " +
            "finalWeight INTEGER, registerDate TEXT)";
    private static final String DB_NAME = "users.sqlite";
    private static final int DB_VERSION = 1;
    private SQLiteDatabase db;

    public myOpenHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
        db=this.getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(USERS_TABLE_CREATE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    /*Inserts a new user into the database
    public void insertar(String gender, String birthDate, Integer height, Integer initWeight, Integer finalWeight, String registerDate){
        ContentValues cv = new ContentValues();
        cv.put("genero", gender);
        cv.put("nacimiento", String.valueOf(birthDate));
        cv.put("altura", height);
        cv.put("pesoInicial", initWeight);
        cv.put("pesoFinal", finalWeight);
        cv.put("fechaRegistro", String.valueOf(registerDate));
    }*/
}
