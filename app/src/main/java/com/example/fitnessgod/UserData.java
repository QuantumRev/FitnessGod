package com.example.fitnessgod;

import androidx.appcompat.app.AppCompatActivity;

import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import com.example.fitnessgod.fragments.BasicInfoFragment;
import com.example.fitnessgod.fragments.UserOverviewFragment;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class UserData extends AppCompatActivity {
    private MyOpenHelper bd;
    private SQLiteDatabase sql;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_data);
        bd = new MyOpenHelper(this);
        sql = bd.getWritableDatabase();


        /***
         *Check if there's an existing user, if there is, then show the user info, if there isn't switch to BasicInfoFragment
         */
        FragmentManager fm = getFragmentManager();
        FragmentTransaction transaction=fm.beginTransaction();
        Cursor c = sql.rawQuery("SELECT * FROM users2", null);

        if(c.moveToFirst()){
            User user = new User(c.getInt(0), c.getString(1), c.getString(2), c.getInt(3), c.getInt(4),
                    c.getInt(5), c.getString(6), c.getInt(7));

            System.out.println(user.getGender());
            Bundle bundle=new Bundle();
            bundle.putString("gender",user.getGender());
            bundle.putString("fechaNacimiento",user.getBirthDate());
            bundle.putInt("altura",user.getHeight());
            bundle.putInt("peso",user.getInitWeight());

            UserOverviewFragment frag=new UserOverviewFragment();
            frag.setArguments(bundle);
            transaction.add(R.id.frameUserInfo,frag,"miFragmentoTag");
            transaction.commit();
        }else{
            BasicInfoFragment frag=new BasicInfoFragment();
            transaction.add(R.id.frameUserInfo,frag,"miFragmentoTag");
            transaction.commit();
        }



    }
}
