package com.example.country;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;
import com.example.country.model.Country;
import java.util.ArrayList;
import java.util.List;

public class SQLiteHelper extends SQLiteOpenHelper {
    private Context context;
    private static final String DB_NAME = "country.db";
    private static final int DB_VERSION = 1;

    // Tên bảng và các cột
    private static final String TABLE_COUNTRY = "Country";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_POPULATION = "population";
    private static final String COLUMN_FLAG_RES_ID = "flagResId";

    public SQLiteHelper(@Nullable Context context) {
        super(context, DB_NAME, null, DB_VERSION);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE IF NOT EXISTS " + TABLE_COUNTRY + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAME + " TEXT NOT NULL, " +
                COLUMN_POPULATION + " INTEGER, " +
                COLUMN_FLAG_RES_ID + " INTEGER);";
        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COUNTRY);
        onCreate(db);
    }

    public long insertCountry(Country country) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_NAME, country.getName());
        contentValues.put(COLUMN_POPULATION, country.getPopulation());
        contentValues.put(COLUMN_FLAG_RES_ID, country.getFlagResId());

        long result = db.insert(TABLE_COUNTRY, null, contentValues);
        return result;
    }

    public long insertCountry(String name, long population, int flagResId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_NAME, name);
        contentValues.put(COLUMN_POPULATION, population);
        contentValues.put(COLUMN_FLAG_RES_ID, flagResId);

        long result = db.insert(TABLE_COUNTRY, null, contentValues);
        return result;
    }

    public List<Country> getAllCountries() {
        List<Country> countryList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_COUNTRY, null);

        if (cursor.moveToFirst()) {
            do {
                int flagResId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_FLAG_RES_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME));
                long population = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_POPULATION));

                Country country = new Country(flagResId, name, population);
                countryList.add(country);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return countryList;
    }

    public Country getCountryByName(String countryName) {
        SQLiteDatabase db = this.getReadableDatabase();
        Country country = null;

        Cursor cursor = db.query(TABLE_COUNTRY, null,
                COLUMN_NAME + " = ?",
                new String[]{countryName},
                null, null, null);

        if (cursor.moveToFirst()) {
            int flagResId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_FLAG_RES_ID));
            String name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME));
            long population = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_POPULATION));

            country = new Country(flagResId, name, population);
        }

        cursor.close();
        return country;
    }

    public int updateCountry(String oldName, Country newCountry) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_NAME, newCountry.getName());
        contentValues.put(COLUMN_POPULATION, newCountry.getPopulation());
        contentValues.put(COLUMN_FLAG_RES_ID, newCountry.getFlagResId());

        return db.update(TABLE_COUNTRY, contentValues,
                COLUMN_NAME + " = ?",
                new String[]{oldName});
    }

    public int deleteCountry(String name) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_COUNTRY, COLUMN_NAME + " = ?",
                new String[]{name});
    }

    public void deleteAllCountries() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM " + TABLE_COUNTRY);
    }

    public boolean isCountryExists(String name) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_COUNTRY, null,
                COLUMN_NAME + " = ?",
                new String[]{name},
                null, null, null);

        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public int getCountryCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_COUNTRY, null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        return count;
    }
}