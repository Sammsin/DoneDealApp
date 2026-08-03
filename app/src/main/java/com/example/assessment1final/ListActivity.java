package com.example.assessment1final;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class ListActivity extends AppCompatActivity implements RVAdapter.ItemClickListener {

    RVAdapter RVAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.list_activity);
        Bundle extras = getIntent().getExtras();
        FloatingActionButton home = findViewById(R.id.homebutt);

        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ListActivity.this, MainActivity.class);
                startActivity(intent);
            }});

        int type = 0;
        if (extras != null)
            type = extras.getInt("vehicle", 0);

        ArrayList<String> name = new ArrayList<>();
        ArrayList<Integer> image = new ArrayList<>();

        String[] vehicleList;
        if (type == 1) {
            name.add("Chevrolet Camaro 1989");
            name.add("Chevrolet Corvette Chevrolet Corvette Stingray 19");
            name.add("2013 VW Beetle");
            name.add("1989 Porsche 944");
            image.add(R.drawable.car1);
            image.add(R.drawable.car2);
            image.add(R.drawable.car3);
            image.add(R.drawable.car4);
        }
        else if (type == 2){
            name.add("Kawasaki ZR-7");
            name.add("Honda CBR");
            name.add("KTM SX");
            name.add("BMW R1150gs4");
            image.add(R.drawable.bike1);
            image.add(R.drawable.bike2);
            image.add(R.drawable.bike3);
            image.add(R.drawable.bike4);
        }
        else {
            name.add("Livestock Truck");
            name.add("NIU KQi3 Pro Electric Kick Scooter");
            name.add("Peugeot partner professional");
            image.add(R.drawable.other1);
            image.add(R.drawable.other2);
            image.add(R.drawable.other3);
        }

        RecyclerView recyclerView = findViewById(R.id.rv);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        RVAdapter = new RVAdapter(this, type, name, image);
        RVAdapter.setClickListener(this);
        recyclerView.setAdapter(RVAdapter);
    }

    @Override
    public void onItemClick(View view, int position) {
        Intent send = new Intent(ListActivity.this, ItemActivity.class);
        send.putExtra("image", RVAdapter.getPicture(position));
        send.putExtra("position", position);
        send.putExtra("type", RVAdapter.gettype());
        startActivity(send);
    }
}
