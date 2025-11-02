package com.rosaldo.whackville;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class Database extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "LEADERBOARD";
    private static final String TABLE_NAME_EASY = "EasyLeaderboard";
    private static final String TABLE_NAME_MEDIUM = "MediumLeaderboard";
    private static final String TABLE_NAME_HARD = "HardLeaderboard";
    private static final String COL_USERNAME = "USERNAME";
    private static final String COL_SCORE = "SCORE";

    public Database(@Nullable Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_NAME_EASY + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, " + COL_USERNAME + " TEXT, " + COL_SCORE + " INTEGER)");
        db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_NAME_MEDIUM + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, " + COL_USERNAME + " TEXT, " + COL_SCORE + " INTEGER)");
        db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_NAME_HARD + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, " + COL_USERNAME + " TEXT, " + COL_SCORE + " INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME_EASY);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME_MEDIUM);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME_HARD);
        onCreate(db);
    }

    // Insert score into Easy leaderboard
    public void insertScoreEasy(String username, int score) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USERNAME, username);
        values.put(COL_SCORE, score);
        db.insert(TABLE_NAME_EASY, null, values);
        db.close();
    }

    // Insert score into Normal leaderboard
    public void insertScoreNormal(String username, int score) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USERNAME, username);
        values.put(COL_SCORE, score);
        db.insert(TABLE_NAME_MEDIUM, null, values);
        db.close();
    }

    // Insert score into Hard leaderboard
    public void insertScoreHard(String username, int score) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USERNAME, username);
        values.put(COL_SCORE, score);
        db.insert(TABLE_NAME_HARD, null, values);
        db.close();
    }

    public List<String> getLeaderboard(String difficulty) {
        List<String> leaderboard = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String tableName;

        // Determine the table name based on the difficulty
        switch (difficulty.toUpperCase()) {
            case "EASY":
                tableName = TABLE_NAME_EASY;
                break;
            case "MEDIUM":
                tableName = TABLE_NAME_MEDIUM;
                break;
            case "HARD":
                tableName = TABLE_NAME_HARD;
                break;
            default:
                return leaderboard; // Return an empty leaderboard if the difficulty is invalid
        }

        // Query the respective leaderboard table
        Cursor cursor = db.query(tableName, new String[]{COL_USERNAME, COL_SCORE}, null, null, null, null, COL_SCORE + " DESC");

        // Check if the cursor is empty
        if (cursor != null && cursor.getCount() > 0) {
            // Iterate through the cursor and construct the leaderboard list
            while (cursor.moveToNext()) {
                String username = cursor.getString(cursor.getColumnIndex(COL_USERNAME));
                int score = cursor.getInt(cursor.getColumnIndex(COL_SCORE));
                leaderboard.add(username + ": " + score);
            }
        }

        // Close the cursor
        if (cursor != null) {
            cursor.close();
        }

        return leaderboard;
    }

//    public void deleteAllData() {
//        SQLiteDatabase db = this.getWritableDatabase();
//        // Delete all rows from Easy leaderboard table
//        db.delete(TABLE_NAME_EASY, null, null);
//        // Delete all rows from Medium leaderboard table
//        db.delete(TABLE_NAME_MEDIUM, null, null);
//        // Delete all rows from Hard leaderboard table
//        db.delete(TABLE_NAME_HARD, null, null);
//        db.close();
//    }

}