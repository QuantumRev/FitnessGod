package com.example.fitnessgod;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class userInfoResult extends AppCompatActivity {
    private TextView tvSexo;
    private TextView tvPesoResult;
    private TextView tvFechaResult;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_info_result);
        //tvSexo = findViewById(R.id.tvSexo);
        //tvPesoResult = findViewById(R.id.tvPesoResult);
        //tvFechaResult = findViewById(R.id.tvFechaResult);

        Bundle b=getIntent().getExtras();
        boolean sexo = b.getBoolean("hombreMujer");
        if(sexo){
            tvSexo.setText("Hombre");
        }else{
            tvSexo.setText("Mujer");
        }
        tvPesoResult.setText(String.valueOf(b.getInt("peso")));
        tvFechaResult.setText(b.getString("fechaNacimiento"));


    }
}
