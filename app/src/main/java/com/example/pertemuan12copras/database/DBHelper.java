package com.example.pertemuan12copras.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "spkcopras.db";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE alternatif (id INTEGER PRIMARY KEY AUTOINCREMENT, nama TEXT, " +
                "k1 REAL, k2 REAL, k3 REAL, k4 REAL, k5 REAL, k6 REAL, k7 REAL, k8 REAL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int
            oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS alternatif");
        onCreate(db);
    }

    public boolean insert(String nama, double[] kriteria)
    {
        ContentValues values = new ContentValues();
        values.put("nama", nama);
        for (int i = 0; i < 8; i++) values.put("k" + (i +
                1), kriteria[i]);
        SQLiteDatabase db = this.getWritableDatabase();
        return db.insert("alternatif", null, values) !=
                1;
    }

    public boolean update(int id, String nama, double[] kriteria) {
        ContentValues values = new ContentValues();
        values.put("nama", nama);
        for (int i = 0; i < 8; i++) values.put("k" + (i + 1), kriteria[i]);
        return
                this.getWritableDatabase().update("alternatif", values, "id=?", new String[]{String.valueOf(id)}) > 0;
    }

    public Cursor getAll() {
        return this.getReadableDatabase().rawQuery("SELECT * FROM alternatif", null);
    }

    public boolean delete(int id) {
        return
                this.getWritableDatabase().delete("alternatif", "id=?",
                        new String[]{String.valueOf(id)}) > 0;
    }
}
