package com.example.fitnessgod;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fitnessgod.listElements.exerciseElement;

import java.util.ArrayList;

public class recyclerViewAdapter extends RecyclerView.Adapter<recyclerViewAdapter.ViewHold>  {


    private static final String TAG = "Adapter";

    private ArrayList<exerciseElement> exerciseElements;
    //final private ListItemClickListener mOnClickListener;
    /*
    public recyclerViewAdapter(ArrayList<exerciseElement> elements, ListItemClickListener listener) {
        this.exerciseElements = elements;
        mOnClickListener = listener;
    }*/
    public recyclerViewAdapter(ArrayList<exerciseElement> elements) {
        this.exerciseElements = elements;
       // mOnClickListener = null;
    }

    @NonNull
    @Override
    public ViewHold onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item_excersise, parent, false);
        return new ViewHold(view);

    }


    @Override
    public void onBindViewHolder(@NonNull ViewHold holder, int position) {
        exerciseElement element = exerciseElements.get(position);
        holder.excName.setText(element.getName());
        holder.excImg.setImageResource(element.getImage());
    }

    @Override
    public int getItemCount() {
        return exerciseElements.size();
    }

    public interface ListItemClickListener {
        void onphoneListClick(int clickedItemIndex);
    }

    public class ViewHold extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView excName;
        ImageView excImg;

        public ViewHold(@NonNull View itemView) {
            super(itemView);
            itemView.setOnClickListener(this);
            //hooks
            excName = itemView.findViewById(R.id.excName);
            excImg = itemView.findViewById(R.id.excImageButton);
        }
        @Override
        public void onClick(View v) {
            int clickedPosition = getAdapterPosition();
            //mOnClickListener.onphoneListClick(clickedPosition);
            Log.v(TAG, "Clicked");
        }
    }

}
