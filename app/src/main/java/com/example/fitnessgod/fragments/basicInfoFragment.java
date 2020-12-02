package com.example.fitnessgod.fragments;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.NumberPicker;
import android.widget.TextView;

import com.example.fitnessgod.R;

import java.util.Calendar;
//Fragment lodged in the userData Activity, recives the user's basic info
public class basicInfoFragment extends android.app.Fragment {
    private TextView tvFechaInput;
    private TextView tvAlturaInput;
    private TextView tvPesoInput;
    private DatePickerDialog.OnDateSetListener mDateSetListener;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_basic_info,container, false);
        Button button = view.findViewById(R.id.btnSiguiente);
        TextView fecNac = view.findViewById(R.id.tvFechaNacimiento);
        tvFechaInput = view.findViewById(R.id.tvFechaNacimientoInput);
        //OnClickListener used to obtain user birth date
        tvFechaInput.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Calendar cal = Calendar.getInstance();
                int year = cal.get(Calendar.YEAR);
                int month = cal.get(Calendar.MONTH);
                int day = cal.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog dialog = new DatePickerDialog(getActivity(),android.R.style.Theme_Holo_Dialog_NoActionBar_MinWidth,mDateSetListener,year,month,day);
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                dialog.show();

            }
        });

        fecNac.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Calendar cal = Calendar.getInstance();
                int year = cal.get(Calendar.YEAR);
                int month = cal.get(Calendar.MONTH);
                int day = cal.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog dialog = new DatePickerDialog(getActivity(),android.R.style.Theme_Holo_Dialog_NoActionBar_MinWidth,mDateSetListener,year,month,day);
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                dialog.show();

            }
        });
        //OnClickListener used to obtain user height
        TextView tvAltura = view.findViewById(R.id.tvAltura);
        tvAlturaInput = view.findViewById(R.id.tvAlturaInput);
        tvAltura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Dialog d = new Dialog(getActivity());
                d.setTitle("NumberPicker");
                d.setContentView(R.layout.dialog);
                d.setTitle("Altura");
                Button b1 = (Button) d.findViewById(R.id.button1);
                Button b2 = (Button) d.findViewById(R.id.button2);
                final NumberPicker np = (NumberPicker) d.findViewById(R.id.numberPicker1);
                np.setMaxValue(200); // max value 220
                np.setMinValue(100);   // min value 100
                np.setWrapSelectorWheel(false);
                //np.setOnValueChangedListener(this);
                b1.setOnClickListener(new View.OnClickListener()
                {
                    @Override
                    public void onClick(View v) {
                        tvAlturaInput.setText(String.valueOf(np.getValue())); //set the value to textview
                        d.dismiss();
                    }
                });
                b2.setOnClickListener(new View.OnClickListener()
                {
                    @Override
                    public void onClick(View v) {
                        System.out.println("Salida number picker");
                        d.dismiss(); // dismiss the dialog
                    }
                });
                d.show();
            }
        });

        TextView tvPeso = view.findViewById(R.id.tvPeso);
        tvPesoInput = view.findViewById(R.id.tvPesoInput);
        tvPeso.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Dialog d = new Dialog(getActivity());
                d.setTitle("NumberPicker");
                d.setContentView(R.layout.dialog);
                Button b1 = (Button) d.findViewById(R.id.button1);
                Button b2 = (Button) d.findViewById(R.id.button2);
                final NumberPicker np = (NumberPicker) d.findViewById(R.id.numberPicker1);
                np.setMaxValue(100); // max value 100
                np.setMinValue(0);   // min value 0
                np.setWrapSelectorWheel(false);
                //np.setOnValueChangedListener(this);
                b1.setOnClickListener(new View.OnClickListener()
                {
                    @Override
                    public void onClick(View v) {
                        tvAlturaInput.setText(String.valueOf(np.getValue())); //set the value to textview
                        d.dismiss();
                    }
                });
                b2.setOnClickListener(new View.OnClickListener()
                {
                    @Override
                    public void onClick(View v) {
                        d.dismiss(); // dismiss the dialog
                    }
                });
                d.show();
            }
        });
        mDateSetListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                month+=1;

                tvFechaInput.setText(dayOfMonth+"/"+month+"/"+year+"  ");
            }
        };


        return view;
    }


}
