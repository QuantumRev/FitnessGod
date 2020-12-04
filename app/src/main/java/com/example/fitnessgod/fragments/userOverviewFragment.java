package com.example.fitnessgod.fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.example.fitnessgod.CircleProgressBar;
import com.example.fitnessgod.R;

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

        Bundle b=this.getArguments();
        boolean sexo = b.getBoolean("hombreMujer");
        if(sexo){
            tvSexoOutput.setText("Hombre");
        }else{
            tvSexoOutput.setText("Mujer");
        }
        int altura = b.getInt("altura");
        int peso = b.getInt("peso");
        tvPesoOutput.setText(peso+" Kg");
        tvAlturaOutput.setText(altura+" cm");

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("d/MM/yyyy");
        LocalDate birthDate = LocalDate.parse(b.getString("fechaNacimiento"),dtf);
        LocalDate currentDate = LocalDate.now();
        tvEdadOutput.setText(String.valueOf(calculateAge(birthDate,currentDate)));
        progress.setProgress(peso/((altura/100)^2));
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
