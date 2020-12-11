package com.example.fitnessgod;

import android.app.Activity;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.WindowManager;



import com.example.fitnessgod.R;

public class ShownElement extends Activity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.shown_element);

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
    }

}
