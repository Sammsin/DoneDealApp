package com.example.assessment1final;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class ItemActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.item_activity);
        
        TextView vehN = findViewById(R.id.itemTitle);
        TextView vehP = findViewById(R.id.itemPr);
        TextView vehDes = findViewById(R.id.itemDes);
        ImageView vehIm = findViewById(R.id.cardImage);
        
        FloatingActionButton back = findViewById(R.id.backbtn);
        FloatingActionButton home = findViewById(R.id.homebtn);

        ImageButton OpenWebsite = findViewById(R.id.Ad);
        back.setOnClickListener(v -> {
            int category = getIntent().getIntExtra("type", 0);
            Intent intent = new Intent(ItemActivity.this, ListActivity.class);
            intent.putExtra("vehicle", category);
            startActivity(intent);
        });

        home.setOnClickListener(v -> {
            Intent intent = new Intent(ItemActivity.this, MainActivity.class);
            startActivity(intent);
        });
        
        OpenWebsite.setOnClickListener(v -> {
            int position = getIntent().getIntExtra("position", 0);

            int category = getIntent().getIntExtra("type", 0);

            String arrayName = "";
            if (category == 1) {arrayName = "CarWebsites";}
            else if (category == 2) {arrayName = "bikesWebsites";}
            else if (category == 3) {arrayName = "OtherWebsites";}

            String[] websiteUrls = getResources().getStringArray(getResources().getIdentifier(arrayName, "array", getPackageName()));

            if (position >= 0 && position < websiteUrls.length) {
                String url = websiteUrls[position];

                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(intent);
            }
            else {
                Toast.makeText(ItemActivity.this, "Please select an item :)", Toast.LENGTH_SHORT).show();
            }
        });

        Bundle extras = getIntent().getExtras();
        int image = 0;
        int type;

        if (extras != null) {
            extras.getInt("image");
            vehIm.setImageResource(extras.getInt("image"));
            int position = (int)extras.get("position");
            type = extras.getInt("type");
            switch (type){
                case 0:
                    vehN.setText(getString(R.string.errorCase));
                    vehP.setText(getString(R.string.errorCase));
                    vehDes.setText(getString(R.string.errorCase));
                    break;
                case 1:
                    vehN.setText(getResources().getStringArray(R.array.cars)[position]);
                    vehP.setText(getResources().getStringArray(R.array.carPrice)[position]);
                    vehDes.setText(getResources().getStringArray(R.array.carDescription)[position]);
                    break;
                case 2:
                    vehN.setText(getResources().getStringArray(R.array.bikes)[position]);
                    vehP.setText(getResources().getStringArray(R.array.bikePrice)[position]);
                    vehDes.setText(getResources().getStringArray(R.array.bikeDescription)[position]);
                    break;
                case 3:
                    vehN.setText(getResources().getStringArray(R.array.other)[position]);
                    vehP.setText(getResources().getStringArray(R.array.otherPrice)[position]);
                    vehDes.setText(getResources().getStringArray(R.array.otherDescription)[position]);
                    break;
            }

        }
    }
}
