package com.example.fitnessgod;

import android.app.Activity;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;


import com.example.fitnessgod.R;

public class ShownElement extends Activity {

    private ImageView image;
    private TextView tvName;
    private TextView tvCalTime;
    private TextView tvReps;
    private TextView tvDescIng;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.shown_element);
        image=findViewById(R.id.ivShownElement);
        tvName=findViewById(R.id.tvNameShown);
        tvCalTime=findViewById(R.id.tvCalTimeShown);
        tvReps=findViewById(R.id.tvRepsShown);
        tvDescIng=findViewById(R.id.tvDescIngShown);
        Bundle b=getIntent().getExtras();

        DisplayMetrics dm = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(dm);
        int width = dm.widthPixels;
        int height = dm.heightPixels;
        getWindow().setLayout((int) (width*.8),(int) (height*.6));
        WindowManager.LayoutParams param = getWindow().getAttributes();
        param.gravity= Gravity.CENTER;
        param.x=0;
        param.y=-20;
        getWindow().setAttributes(param);


        image.setImageResource(b.getInt("image"));
        tvName.setText(b.getString("name"));
        if(b.getBoolean("type")){
            tvCalTime.setText("Duración: "+b.getInt("duration")+" min");
            tvReps.setText("Repeticiones: "+b.getInt("reps"));
            tvDescIng.setText(b.getString("description"));
        }else{
            tvCalTime.setText("Calorias: "+b.getInt("calories"));
            tvDescIng.setText("Ingredientes: \n"+b.getString("ingredients"));
        }

    }

}
