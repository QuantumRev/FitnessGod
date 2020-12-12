package com.example.fitnessgod.fragments;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;


import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.NumberPicker;
import android.widget.RadioButton;
import android.widget.TextView;

import com.example.fitnessgod.R;
import com.example.fitnessgod.Menu;

import java.util.Calendar;

/***
 * Fragment lodged in the userData Activity, receives the user's basic info
 */
public class BasicInfoFragment extends android.app.Fragment {
    private TextView tvFechaInput;
    private TextView tvAlturaInput;
    private TextView tvPesoInput;
    private RadioButton rbMale;
    private RadioButton rbFemale;
    private Button buttonNext;
    private Context context;
    private int userHeight;
    private int userWeight;
    private DatePickerDialog.OnDateSetListener mDateSetListener;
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
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_basic_info,container, false);
        buttonNext= view.findViewById(R.id.btnSiguiente);
        rbMale = view.findViewById(R.id.rbMale);
        rbFemale = view.findViewById(R.id.rbFemale);

        /***
         * OnClickListener used to obtain user birth date
         */
        TextView fecNac = view.findViewById(R.id.tvFechaNacimiento);
        tvFechaInput = view.findViewById(R.id.tvFechaNacimientoInput);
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
                dialog.setButton(DatePickerDialog.BUTTON_POSITIVE, "Aceptar",dialog);
                dialog.setButton(DatePickerDialog.BUTTON_NEGATIVE, "Cancelar",dialog);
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
                dialog.setButton(DatePickerDialog.BUTTON_POSITIVE, "Aceptar",dialog);
                dialog.setButton(DatePickerDialog.BUTTON_NEGATIVE, "Cancelar",dialog);
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                dialog.show();

            }
        });
        mDateSetListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                month+=1;
                String fd = String.valueOf(dayOfMonth);
                String fm = String.valueOf(month);
                if(dayOfMonth<10) {fd = "0"+dayOfMonth;}
                if(month<10) {fm = "0"+month;}
                tvFechaInput.setText(fd + "/" + fm + "/" + year);
            }
        };
        /***
         * Checks if all the fields are filled, if the are, enable the "Next" button
         */
        tvFechaInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                if((tvFechaInput.getText().length()!=0)&&(tvAlturaInput.getText().length()!=0)&&(tvPesoInput.getText().length()!=0)){
                    buttonNext.setEnabled(true);
                } else {
                    buttonNext.setEnabled(false);
                }
            }
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count,
                                          int after) {
                // TODO Auto-generated method stub
            }
            @Override
            public void afterTextChanged(Editable s) {
                // TODO Auto-generated method stub
            }
        });
        /***
         * OnClickListener used to obtain user height
         */
        TextView altura = view.findViewById(R.id.tvAltura);
        tvAlturaInput = view.findViewById(R.id.tvAlturaInput);
        tvAlturaInput.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Dialog d = new Dialog(getActivity(),android.R.style.Theme_Holo_Dialog_NoActionBar_MinWidth);
                d.setTitle("NumberPicker");
                d.setContentView(R.layout.height_picker);
                d.setTitle("Altura");
                Button b1 = (Button) d.findViewById(R.id.button1);
                Button b2 = (Button) d.findViewById(R.id.button2);
                final NumberPicker np = (NumberPicker) d.findViewById(R.id.numberPicker1);
                np.setMaxValue(200); // max value 220
                np.setMinValue(130);   // min value 100
                np.setValue(150);
                np.setWrapSelectorWheel(false);
                //np.setOnValueChangedListener(this);
                b1.setOnClickListener(new View.OnClickListener()
                {
                    @Override
                    public void onClick(View v) {
                        userHeight=np.getValue();
                        tvAlturaInput.setText(String.valueOf(np.getValue()+" cm")); //set the value to textview
                        d.dismiss();
                    }
                });
                b2.setOnClickListener(new View.OnClickListener()
                {
                    @Override
                    public void onClick(View v) {
                        System.out.println("Salida number picker");
                        d.dismiss(); // dismiss the height_picker
                    }
                });
                d.show();
            }
        });
        altura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Dialog d = new Dialog(getActivity(),android.R.style.Theme_Holo_Dialog_NoActionBar_MinWidth);
                d.setTitle("NumberPicker");
                d.setContentView(R.layout.height_picker);
                d.setTitle("Altura");
                Button b1 = (Button) d.findViewById(R.id.button1);
                Button b2 = (Button) d.findViewById(R.id.button2);
                final NumberPicker np = (NumberPicker) d.findViewById(R.id.numberPicker1);
                np.setMaxValue(200); // max value 220
                np.setMinValue(130);   // min value 100
                np.setValue(150);
                np.setWrapSelectorWheel(false);
                //np.setOnValueChangedListener(this);
                b1.setOnClickListener(new View.OnClickListener()
                {
                    @Override
                    public void onClick(View v) {
                        userHeight=np.getValue();
                        tvAlturaInput.setText(String.valueOf(np.getValue()+" cm")); //set the value to textview
                        d.dismiss();
                    }
                });
                b2.setOnClickListener(new View.OnClickListener()
                {
                    @Override
                    public void onClick(View v) {
                        System.out.println("Salida number picker");
                        d.dismiss(); // dismiss the height_picker
                    }
                });
                d.show();
            }
        });
        /***
         * Checks if all the fields are filled, if the are, enable the "Next" button
         */
        tvAlturaInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                if((tvFechaInput.getText().length()!=0)&&(tvAlturaInput.getText().length()!=0)&&(tvPesoInput.getText().length()!=0)){
                    buttonNext.setEnabled(true);
                } else {
                    buttonNext.setEnabled(false);
                }
            }
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count,
                                          int after) {
                // TODO Auto-generated method stub
            }
            @Override
            public void afterTextChanged(Editable s) {
                // TODO Auto-generated method stub
            }
        });

        /***
         * OnClickListener used to obtain user weigth
         */
        TextView peso = view.findViewById(R.id.tvPeso);
        tvPesoInput = view.findViewById(R.id.tvPesoInput);
        tvPesoInput.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Dialog d = new Dialog(getActivity(),android.R.style.Theme_Holo_Dialog_NoActionBar_MinWidth);
                d.setTitle("NumberPicker");
                d.setContentView(R.layout.weight_picker);
                Button b1 = (Button) d.findViewById(R.id.button1);
                Button b2 = (Button) d.findViewById(R.id.button2);
                final NumberPicker np = (NumberPicker) d.findViewById(R.id.numberPicker1);
                np.setMaxValue(200); // max value 200
                np.setMinValue(30);   // min value 30
                np.setValue(70);
                np.setWrapSelectorWheel(false);
                //np.setOnValueChangedListener(this);
                b1.setOnClickListener(new View.OnClickListener()
                {
                    @Override
                    public void onClick(View v) {
                        userWeight=np.getValue();
                        tvPesoInput.setText(String.valueOf(np.getValue())+" Kg"); //set the value to textview
                        d.dismiss();
                    }
                });
                b2.setOnClickListener(new View.OnClickListener()
                {
                    @Override
                    public void onClick(View v) {
                        d.dismiss(); // dismiss the weight_picker
                    }
                });
                d.show();
            }
        });
        peso.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Dialog d = new Dialog(getActivity(),android.R.style.Theme_Holo_Dialog_NoActionBar_MinWidth);
                d.setTitle("NumberPicker");
                d.setContentView(R.layout.weight_picker);
                Button b1 = (Button) d.findViewById(R.id.button1);
                Button b2 = (Button) d.findViewById(R.id.button2);
                final NumberPicker np = (NumberPicker) d.findViewById(R.id.numberPicker1);
                np.setMaxValue(200); // max value 200
                np.setMinValue(30);   // min value 30
                np.setValue(70);
                np.setWrapSelectorWheel(false);
                //np.setOnValueChangedListener(this);
                b1.setOnClickListener(new View.OnClickListener()
                {
                    @Override
                    public void onClick(View v) {
                        userWeight=np.getValue();
                        tvPesoInput.setText(String.valueOf(np.getValue())+" Kg"); //set the value to textview
                        d.dismiss();
                    }
                });
                b2.setOnClickListener(new View.OnClickListener()
                {
                    @Override
                    public void onClick(View v) {
                        d.dismiss(); // dismiss the weight_picker
                    }
                });
                d.show();
            }
        });
        /***
         * Checks if all the fields are filled, if the are, enable the "Next" button
         */
        tvPesoInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                if((tvFechaInput.getText().length()!=0)&&(tvAlturaInput.getText().length()!=0)&&(tvPesoInput.getText().length()!=0)){
                    buttonNext.setEnabled(true);
                } else {
                    buttonNext.setEnabled(false);
                }
            }
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count,
                                          int after) {
                // TODO Auto-generated method stub
            }
            @Override
            public void afterTextChanged(Editable s) {
                // TODO Auto-generated method stub
            }
        });


        /***
         *  OnClickListener used on the "Next" button, saves the user date on a bundle then starts the UserOverviewFragment
         */
        buttonNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle bundle=new Bundle();
                if(rbMale.isChecked()){
                    bundle.putString("gender","Hombre");
                }else{
                    bundle.putString("gender","Mujer");
                }
                bundle.putString("fechaNacimiento",tvFechaInput.getText().toString());
                bundle.putInt("altura",userHeight);
                bundle.putInt("peso",userWeight);

                UserOverviewFragment frag2=new UserOverviewFragment();
                frag2.setArguments(bundle);
                android.app.FragmentManager fm = getFragmentManager();
                android.app.FragmentTransaction transaction=fm.beginTransaction();
                transaction.replace(R.id.frameUserInfo,frag2,"miFragmentoTag");
                transaction.commit();
            }
        });

        return view;
    }


}
