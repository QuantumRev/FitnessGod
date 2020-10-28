package com.example.fitnessgod.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.example.fitnessgod.R;

public class sexFragment extends Fragment {


    public sexFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_sex,container, false);
        Button button = view.findViewById(R.id.btnSiguiente);
        button.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                setFrag2();
            }
        });

        return view;
    }

    public void setFrag2(){
        //FragmentRight frag2=new FragmentRight();
        FragmentManager fm = getFragmentManager();
        FragmentTransaction transaction=fm.beginTransaction();
        /*
        transaction.replace(R.id.framelayout2,frag2,"miFragmentoTag");
        transaction.commit();
        */

    }
}
