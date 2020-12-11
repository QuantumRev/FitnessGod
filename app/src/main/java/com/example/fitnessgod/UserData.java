package com.example.fitnessgod;

import androidx.appcompat.app.AppCompatActivity;

import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.os.Bundle;

import com.example.fitnessgod.fragments.BasicInfoFragment;


public class UserData extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_data);
        BasicInfoFragment frag=new BasicInfoFragment();
        //userOverviewFragment frag = new userOverviewFragment();
        FragmentManager fm = getFragmentManager();
        FragmentTransaction transaction=fm.beginTransaction();
        transaction.add(R.id.frameUserInfo,frag,"miFragmentoTag");
        transaction.commit();

    }
}
