package com.example.leims2;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;

public class assign extends AppCompatActivity {

    ImageView img;
    AutoCompleteTextView selectName;
    TextInputEditText id;
    int currentQuantity = 0; // Stores quantity of selected equipment
    LimsDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_assign);

        selectName = findViewById(R.id.selectName);
        id = findViewById(R.id.id);
        img = findViewById(R.id.back_page_assign);

        TextInputEditText assignDate = findViewById(R.id.assigndate);
        TextInputEditText returnDate = findViewById(R.id.returnDate);

        TextInputEditText usernameEt = findViewById(R.id.username);
        TextInputEditText usercodeEt = findViewById(R.id.usercode);
        TextInputEditText usercontactEt = findViewById(R.id.usercontact);

        MaterialButton btnAssign = findViewById(R.id.btnAssign);

        db = new LimsDatabase(this);

        // ====== Date pickers ======
        assignDate.setOnClickListener(v -> showDatePicker(assignDate));
        returnDate.setOnClickListener(v -> showDatePicker(returnDate));

        // ====== Back button ======
        img.setOnClickListener(view -> {
            Intent intent = new Intent(assign.this, dashboard.class);
            startActivity(intent);
        });

        // ====== Load equipment names and quantities ======
        Cursor cursor = db.getReadableDatabase().rawQuery(
                "SELECT id, name, quantity FROM equipment_data WHERE status='Available'", null);

        ArrayList<String> equipmentNames = new ArrayList<>();
        HashMap<String, String> nameIdMap = new HashMap<>();
        HashMap<String, Integer> nameQuantityMap = new HashMap<>();

        while (cursor.moveToNext()) {
            String idValue = cursor.getString(0);
            String nameValue = cursor.getString(1);
            int quantityValue = cursor.getInt(2);

            equipmentNames.add(nameValue);
            nameIdMap.put(nameValue, idValue);
            nameQuantityMap.put(nameValue, quantityValue);
        }
        cursor.close();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, equipmentNames);
        selectName.setAdapter(adapter);

        // ====== When user selects equipment ======
        selectName.setOnItemClickListener((parent, view, position, rowId) -> {
            String selectedName = (String) parent.getItemAtPosition(position);
            id.setText(nameIdMap.get(selectedName));
            currentQuantity = nameQuantityMap.get(selectedName);
        });

        // ====== Assign Equipment button ======
        btnAssign.setOnClickListener(view -> {
            String selectedName = selectName.getText().toString();
            String equipmentIdStr = id.getText().toString();

            if (selectedName.isEmpty() || equipmentIdStr.isEmpty() ||
                    usernameEt.getText().toString().isEmpty() ||
                    assignDate.getText().toString().isEmpty() ||
                    returnDate.getText().toString().isEmpty()) {

                Toast.makeText(assign.this, "Please fill all fields!", Toast.LENGTH_SHORT).show();
                return;
            }

            int equipmentId = Integer.parseInt(equipmentIdStr);

            // Insert assignment
            boolean inserted = db.insertAssignment(
                    equipmentId,
                    selectedName,
                    usernameEt.getText().toString(),
                    usercodeEt.getText().toString(),
                    usercontactEt.getText().toString(),
                    assignDate.getText().toString(),
                    returnDate.getText().toString()
            );

            if (inserted) {
                int newQuantity = currentQuantity - 1;
                boolean updated = db.updateEquipmentQuantity(equipmentId, newQuantity);

                if (updated) {
                    Toast.makeText(assign.this, "Equipment assigned successfully!", Toast.LENGTH_SHORT).show();
                    currentQuantity = newQuantity; // Update currentQuantity
                    usercodeEt.setText("");
                    usernameEt.setText("");
                    usercontactEt.setText("");
                    assignDate.setText("");
                    returnDate.setText("");
                    
                } else {
                    Toast.makeText(assign.this, "Failed to update equipment quantity!", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(assign.this, "Failed to assign equipment!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Helper method for showing date picker
    private void showDatePicker(TextInputEditText editText) {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                assign.this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    String date = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                    editText.setText(date);
                },
                year, month, day
        );

        datePickerDialog.show();
    }
}
