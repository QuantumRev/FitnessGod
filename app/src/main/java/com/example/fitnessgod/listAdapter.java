package com.example.fitnessgod;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.fitnessgod.listElements.exerciseElement;

import java.util.ArrayList;

public class listAdapter extends ArrayAdapter<exerciseElement> {
    private Context context;
    private int resource;

    public listAdapter(Context context, int resource, ArrayList<exerciseElement> objects) {
        super(context, resource, objects);
        this.context = context;
        this.resource=resource;
    }
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        String excName = getItem(position).getName();
        String excDesc = getItem(position).getDescription();
        int excDuratio = getItem(position).getDuration();
        int excReps = getItem(position).getReps();
        int excImage = getItem(position).getImage();

        exerciseElement proAux = new exerciseElement(excName,excDesc,excDuratio,excReps,excImage);
        LayoutInflater inflater = LayoutInflater.from(context);
        convertView = inflater.inflate(resource,parent,false);
        convertView.setHorizontalScrollBarEnabled(true);

        ImageView liImnBtn = (ImageView)convertView.findViewById(R.id.excImageButton);
        TextView texV = (TextView) convertView.findViewById(R.id.text);

        liImnBtn.setImageResource(excImage);
        texV.setText(excName);

        return convertView;

    }
}
