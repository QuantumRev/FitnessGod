package com.example.fitnessgod.fragments;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;

import com.example.fitnessgod.CircleProgressBar;
import com.example.fitnessgod.R;
import com.example.fitnessgod.menu;
import com.example.fitnessgod.myOpenHelper;
import com.example.fitnessgod.userData;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class userOverviewFragment extends android.app.Fragment {
    private Context context;
    private TextView tvSexoOutput;
    private TextView tvAlturaOutput;
    private TextView tvPesoOutput;
    private TextView tvEdadOutput;
    private CircleProgressBar progress;
    private Button accept;
    private myOpenHelper db;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }
    //Used to get the Context of userData Activity from within the fragment, it has to be done onAttach otherwise it might return nullPointerException
    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        context=getActivity();
    }
    @Override
    public View onCreateView(LayoutInflater inflater,ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_info_overview,container, false);
        tvSexoOutput= view.findViewById(R.id.tvSexoOutput);
        tvAlturaOutput= view.findViewById(R.id.tvAlturaOutput);
        tvPesoOutput= view.findViewById(R.id.tvPesoOutput);
        tvEdadOutput= view.findViewById(R.id.tvEdadOutput);
        progress = view.findViewById(R.id.custom_progressBar);
        accept = view.findViewById(R.id.btnAceptar2);
        db = new myOpenHelper(context);

        Bundle b=this.getArguments();
        boolean sexo = b.getBoolean("hombreMujer");
        if(sexo){
            tvSexoOutput.setText("Hombre");
        }else{
            tvSexoOutput.setText("Mujer");
        }
        final int altura = b.getInt("altura");
        final int peso = b.getInt("peso");
        tvPesoOutput.setText(peso+" Kg");
        tvAlturaOutput.setText(altura+" cm");

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("d/MM/yyyy");
        final LocalDate birthDate = LocalDate.parse(b.getString("fechaNacimiento"),dtf);
        final LocalDate currentDate = LocalDate.now();
        tvEdadOutput.setText(String.valueOf(calculateAge(birthDate,currentDate))+" años");
        progress.setProgress(peso/((altura/100)^2));

        accept.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SQLiteDatabase bh = db.getWritableDatabase();
                ContentValues con = new ContentValues();
                con.put("gender", tvSexoOutput.getText().toString());
                con.put("birthDate", birthDate.toString());
                con.put("height", altura);
                con.put("initWeight", peso);
                con.put("finalWeight", peso);
                con.put("registerDate", currentDate.toString());
                long insertado = bh.insert("users", null, con);

                Intent intent = new Intent (v.getContext(), menu.class);
                startActivityForResult(intent, 0);
            }
        });
        return view;
    }

    public long calculateAge(LocalDate birthDate, LocalDate currentDate) {
        if ((birthDate != null) && (currentDate != null)) {
            return ChronoUnit.YEARS.between(birthDate, currentDate);
        } else {
            return 0;
        }
    }
}
