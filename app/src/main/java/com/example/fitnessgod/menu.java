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
import com.example.fitnessgod.listElements.foodElement;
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

        foodMenu1();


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

    public void foodMenu1(){
        /***
         * Horizontal RecyclerView for Exercices
         */
        ArrayList<Object> excList = new ArrayList<Object>();

        excList.add(new exerciseElement("Prueba","Idk",10,10,R.drawable.ic_profile));
        excList.add(new exerciseElement("Prueba","Idk",10,10,R.drawable.ic_profile));
        excList.add(new exerciseElement("Prueba","Idk",10,10,R.drawable.ic_profile));
        excList.add(new exerciseElement("Prueba","Idk",10,10,R.drawable.ic_profile));
        excList.add(new exerciseElement("Prueba","Idk",10,10,R.drawable.ic_profile));
        excList.add(new exerciseElement("Prueba","Idk",10,10,R.drawable.ic_profile));
        excList.add(new exerciseElement("Prueba","Idk",10,10,R.drawable.ic_profile));

        RecyclerViewAdapter adapter = new RecyclerViewAdapter(excList,true);
        exerciseView=findViewById(R.id.excView);
        exerciseView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        exerciseView.setAdapter(adapter);

        /***
         * Horizontal RecyclerView for Foods
         */
        ArrayList<Object> foodList = new ArrayList<Object>();

        ArrayList<String> ingredients = new ArrayList<String>();
        ingredients.add("Patatas");
        ingredients.add("Huevo");

        foodList.add(new foodElement("Prueba",ingredients,10,R.drawable.breakfast1_underweight));
        foodList.add(new foodElement("Prueba",ingredients,10,R.drawable.breakfast2_underweight));
        foodList.add(new foodElement("Prueba",ingredients,10,R.drawable.lunch1_underweight));
        foodList.add(new foodElement("Prueba",ingredients,10,R.drawable.lunch2_underweight));
        foodList.add(new foodElement("Prueba",ingredients,10,R.drawable.dinner1_underweight));
        foodList.add(new foodElement("Prueba",ingredients,10,R.drawable.dinner2_underweight));



        RecyclerViewAdapter adapter2 = new RecyclerViewAdapter(foodList,false);
        mealView=findViewById(R.id.excView2);
        mealView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        mealView.setAdapter(adapter2);
    }

}
