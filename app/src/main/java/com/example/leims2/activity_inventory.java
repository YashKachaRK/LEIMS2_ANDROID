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

public class activity_inventory extends AppCompatActivity {

    ImageView imgback;
    RecyclerView recyclerView;
    EditText etSearch;
    EquipmentAdapter adapter;
    ArrayList<Equipment> equipmentList;
    LimsDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inventory);

        db = new LimsDatabase(this);

        imgback = findViewById(R.id.back_page_in);
        recyclerView = findViewById(R.id.recyclerEquipment);
        etSearch = findViewById(R.id.etSearchEquipment);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        equipmentList = new ArrayList<>();

        loadEquipment(); // load all equipment from DB

        adapter = new EquipmentAdapter(equipmentList);
        recyclerView.setAdapter(adapter);

        imgback.setOnClickListener(view -> startActivity(new Intent(activity_inventory.this, dashboard.class)));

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

    private void loadEquipment() {
        equipmentList.clear();
        Cursor cursor = db.getReadableDatabase().rawQuery("SELECT * FROM equipment_data", null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                String type = cursor.getString(cursor.getColumnIndexOrThrow("type"));
                String quantity = cursor.getString(cursor.getColumnIndexOrThrow("quantity"));
                String status = cursor.getString(cursor.getColumnIndexOrThrow("status"));

                equipmentList.add(new Equipment(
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
        for (Equipment eq : equipmentList) {
            if (eq.getName().toLowerCase().contains(text.toLowerCase()) ||
                    eq.getType().toLowerCase().contains(text.toLowerCase()) ||
                    eq.getStatus().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(eq);
            }
        }
        adapter.filterList(filteredList);
    }
}
