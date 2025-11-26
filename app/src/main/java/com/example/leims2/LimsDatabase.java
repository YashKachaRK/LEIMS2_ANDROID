package com.example.leims2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class LimsDatabase extends SQLiteOpenHelper {

    private static final String DB_NAME = "LIMS";
    private static final int DB_VERSION = 1;

    public LimsDatabase(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // Admin Login Table
        db.execSQL("CREATE TABLE admin (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT, " +
                "password TEXT)");

        db.execSQL("INSERT INTO admin (username, password) VALUES ('admin', 'admin123')");

        // Equipment Data Table
        db.execSQL("CREATE TABLE equipment_data (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "type TEXT, " +
                "quantity INTEGER, " +
                "status TEXT)");

        // Assign History Table
        db.execSQL("CREATE TABLE assign_history (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "equipment_id INTEGER, " +
                "equipment_name TEXT, " +
                "username TEXT, " +
                "user_code TEXT, " +
                "user_contact TEXT, " +
                "assign_date TEXT, " +
                "return_date TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS admin");
        db.execSQL("DROP TABLE IF EXISTS equipment_data");
        db.execSQL("DROP TABLE IF EXISTS assign_history");
        onCreate(db);
    }

    // Insert Equipment
    public boolean insertEquipment(String name, String type, int quantity, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();

        contentValues.put("name", name);
        contentValues.put("type", type);
        contentValues.put("quantity", quantity);
        contentValues.put("status", status);

        long result = db.insert("equipment_data", null, contentValues);
        db.close();
        return result != -1; // success if not -1
    }

    // Check login credentials
    public boolean checkLogin(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM admin WHERE username=? AND password=?",
                new String[]{username, password}
        );

        boolean result = cursor.getCount() > 0; // true if found
        cursor.close();
        db.close();
        return result;
    }

    // Insert assignment record
    public boolean insertAssignment(int equipmentId, String equipmentName, String username,
                                    String userCode, String userContact, String assignDate, String returnDate) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("equipment_id", equipmentId);
        cv.put("equipment_name", equipmentName);
        cv.put("username", username);
        cv.put("user_code", userCode);
        cv.put("user_contact", userContact);
        cv.put("assign_date", assignDate);
        cv.put("return_date", returnDate);

        long result = db.insert("assign_history", null, cv);
        db.close();
        return result != -1;
    }

    // Update equipment quantity and status
    public boolean updateEquipmentQuantity(int equipmentId, int newQuantity) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("quantity", newQuantity);

        // Change status: if quantity > 0 -> "Available", else "Assigned"
        if (newQuantity > 0) {
            cv.put("status", "Available");
        } else {
            cv.put("status", "Assigned");
        }

        int rows = db.update("equipment_data", cv, "id=?", new String[]{String.valueOf(equipmentId)});
        db.close();
        return rows > 0;
    }

    // Fetch available equipment
    public Cursor getAvailableEquipment() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT id, name, quantity FROM equipment_data WHERE status='Available'", null);
    }
}
