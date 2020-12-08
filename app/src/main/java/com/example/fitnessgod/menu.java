package com.example.fitnessgod;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;

import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.navigation.NavigationView;

public class menu extends AppCompatActivity {
    private NavigationView nv;
    private Toolbar tb;
    private DrawerLayout dl;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        dl = findViewById(R.id.drawer_layout);
        tb = findViewById(R.id.toolbar);
        nv = findViewById(R.id.nav_view);

        setSupportActionBar(tb);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this,dl,tb,R.string.open_nav_drawer,R.string.closed_nav_drawer);
        dl.addDrawerListener(toggle);

        toggle.syncState();



    }
}
