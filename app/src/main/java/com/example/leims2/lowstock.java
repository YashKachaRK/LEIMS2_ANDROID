package com.example.leims2;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class lowstock extends AppCompatActivity {

    ImageView imgback;
    RecyclerView recyclerView;
    EditText etSearch;
    EquipmentAdapter adapter;
    ArrayList<Equipment> lowStockList;
    LimsDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lowstock);

        db = new LimsDatabase(this);

        imgback = findViewById(R.id.back_low);
        recyclerView = findViewById(R.id.recyclerLowStock);
        etSearch = findViewById(R.id.etSearchEquipment);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        lowStockList = new ArrayList<>();

        loadLowStockItems();

        adapter = new EquipmentAdapter(lowStockList);
        recyclerView.setAdapter(adapter);

        imgback.setOnClickListener(view -> startActivity(new Intent(lowstock.this, dashboard.class)));

        // Search functionality
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int i, int i1, int i2) { }
            @Override public void afterTextChanged(Editable editable) { }

            @Override
            public void onTextChanged(CharSequence s, int i, int i1, int i2) {
                filter(s.toString());
            }
        });
    }

    private void loadLowStockItems() {
        lowStockList.clear();
        Cursor cursor = db.getReadableDatabase().rawQuery("SELECT * FROM equipment_data WHERE quantity <= 5", null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                String type = cursor.getString(cursor.getColumnIndexOrThrow("type"));
                String quantity = cursor.getString(cursor.getColumnIndexOrThrow("quantity"));
                String status = cursor.getString(cursor.getColumnIndexOrThrow("status"));

                lowStockList.add(new Equipment(
                        name != null ? name : "",
                        type != null ? type : "",
                        quantity != null ? quantity : "0",
                        status != null ? status : "Unknown"
                ));
            } while (cursor.moveToNext());
            cursor.close();
        }
    }

    private void filter(String text) {
        ArrayList<Equipment> filteredList = new ArrayList<>();
        for (Equipment eq : lowStockList) {
            if (eq.getName().toLowerCase().contains(text.toLowerCase()) ||
                    eq.getType().toLowerCase().contains(text.toLowerCase()) ||
                    eq.getStatus().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(eq);
            }
        }
        adapter.filterList(filteredList);
    }
}
