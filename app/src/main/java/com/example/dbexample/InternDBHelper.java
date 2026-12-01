package com.example.dbexample;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class InternDBHelper extends SQLiteOpenHelper {

    public InternDBHelper(Context context) {
        super(context, "InternDB", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createTable = "CREATE TABLE Company (" +
                "id INTEGER, " +
                "name TEXT, " +
                "address TEXT)";

        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    // Insert Data
    public void insertData(int id, String name, String address) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues value = new ContentValues();

        value.put("id", id);
        value.put("name", name);
        value.put("address", address);

        db.insert("Company", null, value);
    }

    // Read Data
    public Cursor ReadData() {

        SQLiteDatabase db = getReadableDatabase();

        return db.rawQuery("SELECT * FROM Company", null);
    }
}