package com.example.myapplication;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;


import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {

    private final List<Item> itemList;

    public MyAdapter(List<Item> itemList) {
        this.itemList = itemList;
    }

    public static class Item {
        String image;
        String text;
        String muscles;
        String equipment;
        String alternative;
        public Item(String image, String text,String muscles,String equipment,String alternative) {
            this.image = image;
            this.text = text;
            this.muscles=muscles;
            this.equipment=equipment;
            this.alternative=alternative;
        }
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView itemImage;
        TextView itemText;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            itemImage = itemView.findViewById(R.id.itemImg);
            itemText = itemView.findViewById(R.id.itemText);
        }
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_layout, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        Item item = itemList.get(position);

        //holder.itemImage.setImageResource(item.image);

        Glide.with(holder.itemView.getContext())
                .load(item.image)
                .into(holder.itemImage);

        holder.itemText.setText(item.text);
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Toast.makeText(view.getContext(), "Ajde!", Toast.LENGTH_SHORT).show();
                Intent inte=new Intent(view.getContext(),InspectedExercise.class);
                inte.putExtra("Name",item.text);
                inte.putExtra("Img",item.image);
                inte.putExtra("Alternative",item.alternative);
                //inte.putExtra("Requirements",item.requirements);
                inte.putExtra("Equipment",item.equipment);
                inte.putExtra("Muscles",item.muscles);

                view.getContext().startActivity(inte);

            }
        });
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }
    void go(){

    }
}

