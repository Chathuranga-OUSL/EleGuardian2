package com.s22010243.eleguardian.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "EleGuardian.db";
    private static final int DATABASE_VERSION = 1;

    // Table Names
    private static final String TABLE_USERS = "users";
    private static final String TABLE_INCIDENTS = "incidents";

    // Common Columns
    private static final String COL_ID = "id";

    // User Columns
    private static final String COL_FULLNAME = "fullname";
    private static final String COL_USERNAME = "username";
    private static final String COL_EMAIL = "email";
    private static final String COL_PASSWORD = "password";

    // Incident Columns
    private static final String COL_TYPE = "type";
    private static final String COL_LOCATION = "location";
    private static final String COL_DESCRIPTION = "description";
    private static final String COL_STATUS = "status";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // USERS TABLE
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_FULLNAME + " TEXT, " +
                COL_USERNAME + " TEXT, " +
                COL_EMAIL + " TEXT, " +
                COL_PASSWORD + " TEXT)";

        // INCIDENTS TABLE
        String CREATE_INCIDENTS_TABLE = "CREATE TABLE " + TABLE_INCIDENTS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TYPE + " TEXT, " +
                COL_LOCATION + " TEXT, " +
                COL_DESCRIPTION + " TEXT, " +
                COL_STATUS + " TEXT)";

        db.execSQL(CREATE_USERS_TABLE);
        db.execSQL(CREATE_INCIDENTS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INCIDENTS);
        onCreate(db);
    }

    // =====================================================
    // USER REGISTER
    // =====================================================

    public boolean registerUser(String fullname, String username, String email, String password) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COL_FULLNAME, fullname);
        values.put(COL_USERNAME, username);
        values.put(COL_EMAIL, email);
        values.put(COL_PASSWORD, password);

        long result = db.insert(TABLE_USERS, null, values);
        return result != -1;
    }

    // =====================================================
    // USER LOGIN
    // =====================================================

    public boolean loginUser(String username, String password) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_USERS +
                        " WHERE " + COL_USERNAME + "=? AND " + COL_PASSWORD + "=?",
                new String[]{username, password}
        );

        boolean exists = cursor.getCount() > 0;
        cursor.close();

        return exists;
    }

    // =====================================================
    // INSERT INCIDENT
    // =====================================================

    public boolean insertIncident(String type, String location, String description, String status) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COL_TYPE, type);
        values.put(COL_LOCATION, location);
        values.put(COL_DESCRIPTION, description);
        values.put(COL_STATUS, status);

        long result = db.insert(TABLE_INCIDENTS, null, values);
        return result != -1;
    }

    // =====================================================
    // GET ALL INCIDENTS
    // =====================================================

    public Cursor getAllIncidents() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_INCIDENTS + " ORDER BY " + COL_ID + " DESC", null);
    }

    // =====================================================
    // UPDATE INCIDENT
    // =====================================================

    public boolean updateIncident(int id, String type, String location, String description, String status) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COL_TYPE, type);
        values.put(COL_LOCATION, location);
        values.put(COL_DESCRIPTION, description);
        values.put(COL_STATUS, status);

        int rows = db.update(TABLE_INCIDENTS, values, COL_ID + "=?", new String[]{String.valueOf(id)});
        return rows > 0;
    }

    // =====================================================
    // DELETE INCIDENT
    // =====================================================

    public boolean deleteIncident(int id) {

        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_INCIDENTS, COL_ID + "=?", new String[]{String.valueOf(id)});
        return rows > 0;
    }
}