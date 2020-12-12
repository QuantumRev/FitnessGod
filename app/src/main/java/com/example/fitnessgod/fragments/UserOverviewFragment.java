package com.example.fitnessgod.fragments;

import android.app.Activity;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.example.fitnessgod.CircleProgressBar;
import com.example.fitnessgod.MyOpenHelper;
import com.example.fitnessgod.R;
import com.example.fitnessgod.UserInfoResult;
import com.example.fitnessgod.Menu;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/***
 * Fragment lodged in the userData Activity, shows the given data from the user then loads it to the database
 */
public class UserOverviewFragment extends android.app.Fragment {
    private Context context;
    private TextView tvSexoOutput;
    private TextView tvAlturaOutput;
    private TextView tvPesoOutput;
    private TextView tvEdadOutput;
    private CircleProgressBar progress;
    private Button accept;
    private Button change;
    private MyOpenHelper db;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }
    /***
     * Used to get the Context of userData Activity from within the fragment, it has to be done onAttach otherwise it might return nullPointerException
     * @param activity
     */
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
        change = view.findViewById(R.id.btnCambiar);
        db = new MyOpenHelper(context);

        /***
         * Takes the user's data passed from the previous BasicInfoFragment and displays it
         */
        final Bundle b=this.getArguments();
        final int altura = b.getInt("altura");
        final int peso = b.getInt("peso");
        tvSexoOutput.setText(b.getString("gender"));
        tvPesoOutput.setText(peso+" Kg");
        tvAlturaOutput.setText(altura+" cm");
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        final LocalDate birthDate = LocalDate.parse(b.getString("fechaNacimiento"),dtf);
        final LocalDate currentDate = LocalDate.now();
        tvEdadOutput.setText(String.valueOf(calculateAge(birthDate,currentDate))+" años");
        progress.setProgress(peso/((altura/100)^2));

        /***
         * Caculates the user's BMI index and clasifies it
         */
        final int imc = peso/((altura/100)^2);
        final int indice;
        if(imc<20){
            indice = 1;
        }else if(imc>25){
            indice = 3;
        }else{
            indice = 2;
        }

        /***
         * OnClickListener for the accept button, once clicked loads the user's info to the database and starts the next activity
         */
        accept.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SQLiteDatabase bh = db.getWritableDatabase();
                ContentValues con = new ContentValues();
                bh.execSQL("DELETE FROM users2");
                con.put("gender", b.getString("gender"));
                con.put("birthDate", b.getString("fechaNacimiento"));
                con.put("height", altura);
                con.put("initWeight", peso);
                con.put("finalWeight", peso);
                con.put("registerDate", currentDate.toString());
                con.put("indice", indice);
                long insertado = bh.insert("users2", null, con);

                Intent intent = new Intent (v.getContext(), Menu.class);
                startActivityForResult(intent, 0);
            }
        });

        change.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fm = getFragmentManager();
                FragmentTransaction transaction=fm.beginTransaction();
                BasicInfoFragment frag=new BasicInfoFragment();
                transaction.replace(R.id.frameUserInfo,frag,"miFragmentoTag");
                transaction.commit();
            }
        });

        return view;

    }

    /***
     * Calculates the user's age given the user's birthDate and the currentDate
     * @param birthDate user's birthdate
     * @param currentDate current date
     * @return returns the user's age in numbers
     */
    public long calculateAge(LocalDate birthDate, LocalDate currentDate) {
        if ((birthDate != null) && (currentDate != null)) {
            return ChronoUnit.YEARS.between(birthDate, currentDate);
        } else {
            return 0;
        }
    }
}
