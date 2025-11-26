package com.example.leims2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;

public class dashboard extends AppCompatActivity {


    MaterialCardView cardAdd, cardAssign, cardReturn, cardView, cardLow, logOut;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);


        cardAdd = findViewById(R.id.cardAdd);
        cardAssign = findViewById(R.id.cardAssign);
        cardReturn = findViewById(R.id.cardReturn);
        cardView = findViewById(R.id.cardView);
        cardLow = findViewById(R.id.cardLow);
        logOut=findViewById(R.id.logout);

        logOut.setOnClickListener(v -> {

            Intent intent = new Intent(dashboard.this, MainActivity.class);
            startActivity(intent);
        });
        // Add Equipment
        cardAdd.setOnClickListener(v -> {
            Toast.makeText(dashboard.this, "Opening Add Equipment...", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(dashboard.this, add_equipment.class);
            startActivity(intent);
        });

// Assign Equipment
        cardAssign.setOnClickListener(v -> {
            Toast.makeText(dashboard.this, "Opening Assign Equipment...", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(dashboard.this, assign.class);
            startActivity(intent);
        });

// Return Equipment
        cardReturn.setOnClickListener(v -> {
            Toast.makeText(dashboard.this, "Opening Return Equipment...", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(dashboard.this, todayreturn.class);
            startActivity(intent);
        });

// View Equipment
        cardView.setOnClickListener(v -> {
            Toast.makeText(dashboard.this, "Opening Equipment Inventory...", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(dashboard.this, activity_inventory.class);
            startActivity(intent);
        });

// Low Stock
        cardLow.setOnClickListener(v -> {
            Toast.makeText(dashboard.this, "Opening Low Stock Report...", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(dashboard.this, lowstock.class);
            startActivity(intent);
        });


    }
}