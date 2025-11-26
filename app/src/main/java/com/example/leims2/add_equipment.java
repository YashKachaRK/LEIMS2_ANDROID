package com.example.leims2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.button.MaterialButton;

public class add_equipment extends AppCompatActivity {

    ImageView back;
    TextInputEditText etName, etQty;
    AutoCompleteTextView typeDropdown, statusDropdown;
    MaterialButton btnSave;

    LimsDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_equipment);

        db = new LimsDatabase(this);

        back = findViewById(R.id.back_page);
        etName = findViewById(R.id.itAdd);
        etQty = findViewById(R.id.itquantity);

        typeDropdown = findViewById(R.id.ittype);
        statusDropdown = findViewById(R.id.statusDropdown);
        btnSave = findViewById(R.id.btnSaveEquipment);

        // Type Dropdown
        String[] typeItems = {"Glassware", "Chemicals", "Electronics", "Furniture"};
        typeDropdown.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, typeItems));

        // Status Dropdown
        String[] statusItems = {"Available", "In Use", "Under Maintenance", "Damaged"};
        statusDropdown.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, statusItems));

        // Back Button
        back.setOnClickListener(view -> {
            startActivity(new Intent(add_equipment.this, dashboard.class));
        });

        // Save Button Click
        btnSave.setOnClickListener(view -> {

            String name = etName.getText().toString().trim();
            String type = typeDropdown.getText().toString().trim();
            String quantityStr = etQty.getText().toString().trim();
            String status = statusDropdown.getText().toString().trim();

            if (name.isEmpty() || type.isEmpty() || quantityStr.isEmpty() || status.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // Convert quantity to integer
            int quantity = 0;
            try {
                quantity = Integer.parseInt(quantityStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid quantity", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean inserted = db.insertEquipment(name, type, quantity, status);

            if (inserted) {
                Toast.makeText(this, "Equipment Added Successfully", Toast.LENGTH_SHORT).show();
                etName.setText("");
                etQty.setText("");
                typeDropdown.setText("");
                statusDropdown.setText("");
            } else {
                Toast.makeText(this, "Failed to Add Equipment", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
