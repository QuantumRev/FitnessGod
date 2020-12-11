package com.example.fitnessgod;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.Date;

public class myOpenHelper extends SQLiteOpenHelper {
    private static final String USERS_TABLE_CREATE = "CREATE TABLE users2(_id INTEGER PRIMARY KEY AUTOINCREMENT, gender TEXT, birthDate TEXT, height INTEGER, initWeight INTEGER, " +
            "finalWeight INTEGER, registerDate TEXT, indice INTEGER)";
    private static final String DB_NAME = "users2.sqlite";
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


}
