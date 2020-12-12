package com.example.fitnessgod;


import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import androidx.recyclerview.widget.RecyclerView;

import com.example.fitnessgod.listElements.ExerciseElement;
import com.example.fitnessgod.listElements.FoodElement;

import java.util.ArrayList;

public class RecyclerViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private Context context;
    private static final String TAG = "Adapter";
    private static int TYPE_EXER = 1;
    private static int TYPE_FOOD = 2;
    private ArrayList<Object> elements;
    private boolean elementType; //True for exercise, False for food

    public RecyclerViewAdapter(ArrayList<Object> elements, boolean type, Context context) {
        this.elements = elements;
        this.elementType=type;
        this.context=context;
}

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        if(viewType==TYPE_EXER){
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item_excersise, parent, false);
            return new ExerViewHold(view);
        }else{
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item_food, parent, false);
            return new FoodViewHold(view);
        }

    }

    @Override
    public int getItemViewType(int position) {
        if (elementType){
            return TYPE_EXER;
        }else{
            return TYPE_FOOD;
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {

        if (getItemViewType(position) == TYPE_EXER) {
            ExerciseElement element = (ExerciseElement) elements.get(position);
            ((ExerViewHold) holder).excName.setText(element.getName());
            ((ExerViewHold) holder).excImg.setImageResource(element.getImage());

        } else {
            FoodElement element = (FoodElement) elements.get(position);
            ((FoodViewHold) holder).foodName.setText(element.getName());
            ((FoodViewHold) holder).foodImg.setImageResource(element.getImage());
        }
    }

    @Override
    public int getItemCount() {
        return elements.size();
    }


    public class ExerViewHold extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView excName;
        ImageView excImg;

        public ExerViewHold(@NonNull View itemView) {
            super(itemView);
            itemView.setOnClickListener(this);
            //hooks
            excName = itemView.findViewById(R.id.excName);
            excImg = itemView.findViewById(R.id.excImage);
        }
        @Override
        public void onClick(View v) {
            int clickedPosition = getAdapterPosition();
            Intent i = new Intent(context,ShownElement.class);
            Bundle bundle = new Bundle();
            bundle.putString("name",((ExerciseElement) elements.get(clickedPosition)).getName());
            bundle.putString("description",((ExerciseElement) elements.get(clickedPosition)).getDescription());
            bundle.putInt("duration",((ExerciseElement) elements.get(clickedPosition)).getDuration());
            bundle.putInt("reps",((ExerciseElement) elements.get(clickedPosition)).getReps());
            bundle.putInt("image",((ExerciseElement) elements.get(clickedPosition)).getImage());
            bundle.putBoolean("type",true);//Type of element, true for ExerciseElement, false for Food Element
            i.putExtras(bundle);
            context.startActivity(i);
            Log.v(TAG, "Clicked");
        }
    }

    public class FoodViewHold extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView foodName;
        ImageView foodImg;

        public FoodViewHold(@NonNull View itemView) {
            super(itemView);
            itemView.setOnClickListener(this);
            //hooks
            foodName = itemView.findViewById(R.id.foodName);
            foodImg = itemView.findViewById(R.id.foodImage);
        }
        @Override
        public void onClick(View v) {
            int clickedPosition = getAdapterPosition();
            Intent i = new Intent(context,ShownElement.class);
            Bundle bundle = new Bundle();
            bundle.putString("name",((FoodElement) elements.get(clickedPosition)).getName());
            bundle.putStringArrayList("ingredients",((FoodElement) elements.get(clickedPosition)).getIngredients());
            bundle.putInt("calories",((FoodElement) elements.get(clickedPosition)).getCalories());
            bundle.putInt("image",((FoodElement) elements.get(clickedPosition)).getImage());
            bundle.putBoolean("type",false);//Type of element, true for ExerciseElement, false for Food Element
            i.putExtras(bundle);
            context.startActivity(i);
            Log.v(TAG, "Clicked");
        }

    }

}
