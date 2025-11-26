package com.example.leims2;

import android.database.Cursor;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;

import java.util.ArrayList;
import java.util.List;

public class todayreturn extends AppCompatActivity {

    RecyclerView recyclerReturn;
    LimsDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_todayreturn);

        MaterialToolbar topAppBar = findViewById(R.id.topAppBar);
        recyclerReturn = findViewById(R.id.recyclerReturn);
        db = new LimsDatabase(this);

        recyclerReturn.setLayoutManager(new LinearLayoutManager(this));

        topAppBar.setNavigationOnClickListener(v -> finish());

        loadAssignData();
    }

    private void loadAssignData() {
        List<AssignmentModel> list = new ArrayList<>();
        Cursor cursor = db.getReadableDatabase().rawQuery("SELECT * FROM assign_history", null);

        while (cursor.moveToNext()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
            int equipId = cursor.getInt(cursor.getColumnIndexOrThrow("equipment_id"));
            String equipName = cursor.getString(cursor.getColumnIndexOrThrow("equipment_name"));
            String username = cursor.getString(cursor.getColumnIndexOrThrow("username"));
            String userCode = cursor.getString(cursor.getColumnIndexOrThrow("user_code"));
            String userContact = cursor.getString(cursor.getColumnIndexOrThrow("user_contact"));
            String assignDate = cursor.getString(cursor.getColumnIndexOrThrow("assign_date"));
            String returnDate = cursor.getString(cursor.getColumnIndexOrThrow("return_date"));

            list.add(new AssignmentModel(id, equipId, equipName, username, userCode, userContact, assignDate, returnDate));
        }

        cursor.close();

        AssignmentAdapter adapter = new AssignmentAdapter(list, assignment -> {
            // 1️⃣ Increase equipment quantity
            db.updateEquipmentQuantity(assignment.getEquipId(), getUpdatedQuantity(assignment.getEquipId()));

            // 2️⃣ Delete from assign_history
            db.getWritableDatabase().delete("assign_history", "id=?", new String[]{String.valueOf(assignment.getId())});

            // 3️⃣ Refresh list
            loadAssignData();
        });

        recyclerReturn.setAdapter(adapter);
    }

    private int getUpdatedQuantity(int equipId) {
        int quantity = 0;
        Cursor cursor = db.getReadableDatabase().rawQuery(
                "SELECT quantity FROM equipment_data WHERE id=?", new String[]{String.valueOf(equipId)});
        if (cursor.moveToFirst()) {
            quantity = cursor.getInt(cursor.getColumnIndexOrThrow("quantity"));
        }
        cursor.close();
        return quantity + 1; // increase by 1
    }
}
