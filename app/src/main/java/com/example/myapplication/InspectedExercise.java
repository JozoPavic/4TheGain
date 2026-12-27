package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.android.material.divider.MaterialDivider;

public class InspectedExercise extends AppCompatActivity {
    ImageView imgExercise;
    TextView tvName,tvAlternative,tvEquipment,tvMuscle;
    String alternativeTxt="";
    Button btnAdd;
    RatingBar ratingBar;
    MaterialDivider div;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inspected_exercise);

        imgExercise=findViewById(R.id.imgExercise);
        tvName=findViewById(R.id.tvName);
        tvEquipment=findViewById(R.id.tvEquipment);
        tvAlternative=findViewById(R.id.tvAlternative);
        tvMuscle=findViewById(R.id.tvMuscle);

        btnAdd=findViewById(R.id.btnAdd);
        ratingBar=findViewById(R.id.ratingBar);
        div=findViewById(R.id.div);

        String imgSource=getIntent().getStringExtra("Img");
        //imgExercise.setImageResource(getIntent().getIntExtra("Img", 0));
        Glide.with(getApplicationContext())
                .load(imgSource)
                .into(imgExercise);

        String muscles=getIntent().getStringExtra("Muscles");
        tvMuscle.setText("Muscles: "+muscles);
        tvName.setText(getIntent().getStringExtra("Name"));
        tvEquipment.setText("Equipment: "+getIntent().getStringExtra("Equipment"));
        checkForAlternative(getIntent().getStringExtra("Alternative"));

        Window window = getWindow();
        if (window != null) {
            window.setLayout((int)(getResources().getDisplayMetrics().widthPixels * 0.8),(int)(getResources().getDisplayMetrics().widthPixels * 0.8));
        }

        ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {
            @Override
            public void onRatingChanged(RatingBar ratingBar, float v, boolean b) {
                if(v==5){
                    Toast.makeText(InspectedExercise.this, "5 zvjezdica", Toast.LENGTH_SHORT).show();
                }
            }
        });
        tvAlternative.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Toast.makeText(InspectedExercise.this, "Ajde!", Toast.LENGTH_SHORT).show();
                findAlternative(alternativeTxt);
            }
        });
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(InspectedExercise.this, "Dodaj kasnije!", Toast.LENGTH_SHORT).show();
            }
        });

    }
    void findAlternative(String alternativeTxt){
        for (MyAdapter.Item Item : MainActivity.items) {

            if(Item.text.toLowerCase().equals(alternativeTxt.toLowerCase())){
                //imgExercise.setImageResource(Item.image);
                Glide.with(getApplicationContext())
                        .load(Item.image)
                        .into(imgExercise);

                tvMuscle.setText("Muscles: "+Item.muscles);
                tvName.setText(Item.text);
                tvEquipment.setText("Equipment: "+Item.equipment);
                checkForAlternative(Item.alternative);
                break;
            }

        }
    }
    void checkForAlternative(String txt){
        if(!txt.equals("n")){
            alternativeTxt=getIntent().getStringExtra("Alternative");
            tvAlternative.setText("Alternative:\n"+alternativeTxt);
            tvAlternative.setVisibility(View.VISIBLE);
            div.setVisibility(View.INVISIBLE);
        }else{
            div.setVisibility(View.GONE);
            tvAlternative.setVisibility(View.GONE);
        }
    }
}