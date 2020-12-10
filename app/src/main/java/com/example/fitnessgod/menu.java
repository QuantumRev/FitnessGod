package com.example.fitnessgod;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ListView;

import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fitnessgod.listElements.exerciseElement;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;

public class menu extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    private NavigationView nv;
    private Toolbar tb;
    private DrawerLayout dl;
    private Context context;
    private RecyclerView exerciseView;
    private RecyclerView mealView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        /***
         * DrawerMenu
         */
        dl = findViewById(R.id.drawer_layout);
        tb = findViewById(R.id.toolbar);
        nv = findViewById(R.id.nav_view);

        setSupportActionBar(tb);

        nv.bringToFront();
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this,dl,tb,R.string.open_nav_drawer,R.string.closed_nav_drawer);
        dl.addDrawerListener(toggle);

        toggle.syncState();
        nv.setNavigationItemSelectedListener(this);

        /***
         * Horizontal RecyclerView
         */
        ArrayList<exerciseElement> excList = new ArrayList<exerciseElement>();

        excList.add(new exerciseElement("Prueba","Idk",10,10,R.drawable.ic_profile));
        excList.add(new exerciseElement("Prueba","Idk",10,10,R.drawable.ic_profile));
        excList.add(new exerciseElement("Prueba","Idk",10,10,R.drawable.ic_profile));
        excList.add(new exerciseElement("Prueba","Idk",10,10,R.drawable.ic_profile));
        excList.add(new exerciseElement("Prueba","Idk",10,10,R.drawable.ic_profile));
        excList.add(new exerciseElement("Prueba","Idk",10,10,R.drawable.ic_profile));
        excList.add(new exerciseElement("Prueba","Idk",10,10,R.drawable.ic_profile));
        excList.add(new exerciseElement("Prueba","Idk",10,10,R.drawable.ic_profile));
        excList.add(new exerciseElement("Prueba","Idk",10,10,R.drawable.ic_profile));

        recyclerViewAdapter adapter = new recyclerViewAdapter(excList);

        exerciseView=findViewById(R.id.excView);
        exerciseView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        exerciseView.setAdapter(adapter);

        mealView=findViewById(R.id.excView2);
        mealView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        mealView.setAdapter(adapter);

    }

    @Override
    public void onBackPressed() {
        if(dl.isDrawerOpen(GravityCompat.START)){
            dl.closeDrawer(GravityCompat.START);
        }else{
            super.onBackPressed();
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem){
        return true;
    }

}
