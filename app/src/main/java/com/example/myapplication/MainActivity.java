package com.example.myapplication;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;

import com.google.android.material.navigation.NavigationView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;


import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    public boolean Glutes, Quads, Hamstrings, Calves,Lats, UpperBack, LowerBack, Triceps,Biceps, Chest, Shoulders, Core,open=false;
    public String input="";

    EditText etSearch;
    RecyclerView recyclerViewer;
    public static List<MyAdapter.Item> items = new ArrayList<>();
    List<MyAdapter.Item> displayedList=new ArrayList<>();
    MyAdapter adapter;
    DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Toolbar toolbar;

    ScrollView filterScrollViewer;
    Button btnOpenFilter;
    SwitchCompat btnGlutes, btnQuads, btnHamstrings, btnCalves,btnLats, btnUpperBack, btnLowerBack, btnTriceps,btnBiceps, btnChest, btnShoulders, btnCore;

    TextWatcher textWatcher=new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {}
        @Override
        public void afterTextChanged(Editable editable) {
            input=editable.toString().toLowerCase();
            filter();
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        this.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        btnOpenFilter=findViewById(R.id.btnOpenFilter);
        filterScrollViewer=findViewById(R.id.filterScrollViewer);

        //SWITCH
        btnGlutes = findViewById(R.id.btnGlutes);
        btnQuads = findViewById(R.id.btnQuads);
        btnHamstrings = findViewById(R.id.btnHamstrings);
        btnCalves = findViewById(R.id.btnCalves);
        btnLats = findViewById(R.id.btnLats);
        btnUpperBack = findViewById(R.id.btnUpperBack);
        btnLowerBack = findViewById(R.id.btnLowerBack);
        btnTriceps = findViewById(R.id.btnTriceps);
        btnBiceps = findViewById(R.id.bthBiceps);
        btnChest = findViewById(R.id.btnChest);
        btnShoulders = findViewById(R.id.btnShoulders);
        btnCore = findViewById(R.id.btnCore);

        recyclerViewer=findViewById(R.id.recycleViewer);
        etSearch=findViewById(R.id.etSearch);

        drawerLayout=findViewById(R.id.drawerLayout);
        toolbar = findViewById(R.id.toolbar);

        navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);


        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,R.string.app_name ,R.string.app_name );

        // Add the toggle as a listener to the DrawerLayout
        drawerLayout.addDrawerListener(toggle);
        items.clear();
        displayedList.clear();

// Initialize adapter
        adapter = new MyAdapter(displayedList);
        recyclerViewer.setAdapter(adapter);
        // Synchronize the toggle's state with the linked DrawerLayout
        toggle.syncState();
        recyclerViewer.setLayoutManager(
                new GridLayoutManager(this, 2)
        );

        //Uzima tablicu iz Firebase-a
        DatabaseReference database =FirebaseDatabase.getInstance().getReference("exercises");
        database.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                items.clear();

                for (DataSnapshot exercise : snapshot.getChildren()) {

                    String name = exercise.child("name").getValue(String.class);
                    String muscles = exercise.child("muscles").getValue(String.class);
                    String equipment = exercise.child("equipment").getValue(String.class);
                    String alternative = exercise.child("alternative").getValue(String.class);

                    String image= exercise.child("image").getValue(String.class);
                    //String image="https://img.magnific.com/free-photo/little-cat-sitting-grass_1150-17019.jpg";
                    if (name != null) {

                        MyAdapter.Item newItem = new MyAdapter.Item(
                                image,
                                name,
                                muscles != null ? muscles : "",
                                equipment != null ? equipment : "",
                                alternative != null ? alternative : "n"
                        );

                        items.add(newItem);
                    }
                }

                // Apply existing search and muscle filters
                filter();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(MainActivity.this, "Error: " + error.getMessage(),Toast.LENGTH_LONG).show();
            }
        });



        etSearch.addTextChangedListener(textWatcher);

        btnOpenFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(open==false){
                    open=true;
                    filterScrollViewer.setVisibility(View.VISIBLE);
                    btnOpenFilter.setText("∧");
                }else if(open==true){
                    open=false;
                    filterScrollViewer.setVisibility(View.GONE);
                    btnOpenFilter.setText("v");
                }




            }
        });


        btnBiceps.setOnCheckedChangeListener((button, checked) -> {
            Biceps = checked;
            filter();
        });

        btnGlutes.setOnCheckedChangeListener((button, checked) -> {
            Glutes = checked;
            filter();
        });

        btnQuads.setOnCheckedChangeListener((button, checked) -> {
            Quads = checked;
            filter();
        });

        btnHamstrings.setOnCheckedChangeListener((button, checked) -> {
            Hamstrings = checked;
            filter();
        });

        btnCalves.setOnCheckedChangeListener((button, checked) -> {
            Calves = checked;
            filter();
        });

        btnLats.setOnCheckedChangeListener((button, checked) -> {
            Lats = checked;
            filter();
        });

        btnUpperBack.setOnCheckedChangeListener((button, checked) -> {
            UpperBack = checked;
            filter();
        });

        btnLowerBack.setOnCheckedChangeListener((button, checked) -> {
            LowerBack = checked;
            filter();
        });

        btnTriceps.setOnCheckedChangeListener((button, checked) -> {
            Triceps = checked;
            filter();
        });

        btnBiceps.setOnCheckedChangeListener((button, checked) -> {
            Biceps = checked;
            filter();
        });

        btnChest.setOnCheckedChangeListener((button, checked) -> {
            Chest = checked;
            filter();
        });

        btnShoulders.setOnCheckedChangeListener((button, checked) -> {
            Shoulders = checked;
            filter();
        });

        btnCore.setOnCheckedChangeListener((button, checked) -> {
            Core = checked;
            filter();
        });
    }
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();


        if (id == R.id.armsItem) {
            Toast.makeText(MainActivity.this, "Ajde!", Toast.LENGTH_SHORT).show();
        }
        else if (id == R.id.chestItem) {

        }
        else if (id == R.id.legsItem) {

        }


        return true;
    }
    void filter(){
        displayedList.clear();

        for (MyAdapter.Item Item : items) {

            // ProvjeraImena
            boolean matchesSearch = Item.text.toLowerCase().contains(input);

            // Razdvoji string prema space-u, jer 1 vjezba moze imati vise misica
            String[] muscles = Item.muscles.toLowerCase().split(" ");

            boolean matchesMuscle = true;

            if (Chest && !containsMuscle(muscles, "chest"))
                matchesMuscle = false;

            if (Glutes && !containsMuscle(muscles, "glutes"))
                matchesMuscle = false;

            if (Quads && !containsMuscle(muscles, "quads"))
                matchesMuscle = false;

            if (Hamstrings && !containsMuscle(muscles, "hamstrings"))
                matchesMuscle = false;

            if (Calves && !containsMuscle(muscles, "calves"))
                matchesMuscle = false;

            if (Lats && !containsMuscle(muscles, "lats"))
                matchesMuscle = false;

            if (UpperBack && !containsMuscle(muscles, "upper_back"))
                matchesMuscle = false;

            if (LowerBack && !containsMuscle(muscles, "lower_back"))
                matchesMuscle = false;

            if (Triceps && !containsMuscle(muscles, "triceps"))
                matchesMuscle = false;

            if (Biceps && !containsMuscle(muscles, "biceps"))
                matchesMuscle = false;

            if (Chest && !containsMuscle(muscles, "chest"))
                matchesMuscle = false;

            if (Shoulders && !containsMuscle(muscles, "shoulders"))
                matchesMuscle = false;

            if (Core && !containsMuscle(muscles, "core"))
                matchesMuscle = false;

            // 3. Add Item only if BOTH filters match
            if (matchesSearch && matchesMuscle) {
                displayedList.add(Item);
            }
        }

        adapter.notifyDataSetChanged();
    }
    boolean containsMuscle(String[] muscles, String target) {

        for (int i=0;i<muscles.length;i++) {
            if (muscles[i].equals(target)) {
                return true;
            }
        }

        return false;
    }
}