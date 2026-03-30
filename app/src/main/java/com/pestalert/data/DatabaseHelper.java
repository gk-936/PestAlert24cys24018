package com.pestalert.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.pestalert.model.PestReport;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "pest_alert.db";
    private static final int DATABASE_VERSION = 3;

    public static final String TABLE_REPORTS = "reports";
    public static final String TABLE_USER_LOCATION = "user_location";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_CROP = "crop";
    public static final String COLUMN_PEST = "pest";
    public static final String COLUMN_SEVERITY = "severity_int";
    public static final String COLUMN_LATITUDE = "latitude";
    public static final String COLUMN_LONGITUDE = "longitude";
    public static final String COLUMN_LOCALITY = "locality";
    public static final String COLUMN_IMAGE_PATH = "image_path";
    public static final String COLUMN_TIMESTAMP = "timestamp";

    private static final String TABLE_REPORTS_CREATE =
            "CREATE TABLE " + TABLE_REPORTS + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_CROP + " TEXT, " +
                    COLUMN_PEST + " TEXT, " +
                    COLUMN_SEVERITY + " INTEGER, " +
                    COLUMN_LATITUDE + " REAL, " +
                    COLUMN_LONGITUDE + " REAL, " +
                    COLUMN_LOCALITY + " TEXT, " +
                    COLUMN_IMAGE_PATH + " TEXT, " +
                    COLUMN_TIMESTAMP + " INTEGER" +
                    ");";

    private static final String TABLE_USER_LOCATION_CREATE =
            "CREATE TABLE " + TABLE_USER_LOCATION + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY, " +
                    COLUMN_LATITUDE + " REAL, " +
                    COLUMN_LONGITUDE + " REAL, " +
                    COLUMN_TIMESTAMP + " INTEGER" +
                    ");";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(TABLE_REPORTS_CREATE);
        db.execSQL(TABLE_USER_LOCATION_CREATE);
        seedData(db);
    }

    private void seedData(SQLiteDatabase db) {
        insertSampleReport(db, "Paddy", "Stem Borer", 4, "Tanjavur, Tamil Nadu", 10.7905, 78.7047);
        insertSampleReport(db, "Maize", "Fall Armyworm", 5, "Coimbatore, Tamil Nadu", 11.0168, 76.9558);
        insertSampleReport(db, "Cotton", "Pink Bollworm", 3, "Salem, Tamil Nadu", 11.6643, 78.1460);
    }

    private void insertSampleReport(SQLiteDatabase db, String crop, String pest, int severity, String locality, double lat, double lng) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_CROP, crop);
        values.put(COLUMN_PEST, pest);
        values.put(COLUMN_SEVERITY, severity);
        values.put(COLUMN_LOCALITY, locality);
        values.put(COLUMN_LATITUDE, lat);
        values.put(COLUMN_LONGITUDE, lng);
        values.put(COLUMN_TIMESTAMP, System.currentTimeMillis());
        db.insert(TABLE_REPORTS, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REPORTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER_LOCATION);
        onCreate(db);
    }

    public long insertReport(PestReport report) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CROP, report.getCrop());
        values.put(COLUMN_PEST, report.getPest());
        values.put(COLUMN_SEVERITY, report.getSeverity());
        values.put(COLUMN_LATITUDE, report.getLatitude());
        values.put(COLUMN_LONGITUDE, report.getLongitude());
        values.put(COLUMN_LOCALITY, report.getLocality());
        values.put(COLUMN_IMAGE_PATH, report.getImagePath());
        values.put(COLUMN_TIMESTAMP, report.getTimestamp());
        return db.insert(TABLE_REPORTS, null, values);
    }

    public List<PestReport> getAllReports() {
        List<PestReport> reports = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_REPORTS + " ORDER BY " + COLUMN_TIMESTAMP + " DESC";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                PestReport report = new PestReport();
                report.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                report.setCrop(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CROP)));
                report.setPest(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PEST)));
                report.setSeverity(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SEVERITY)));
                report.setLatitude(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_LATITUDE)));
                report.setLongitude(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_LONGITUDE)));
                report.setLocality(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LOCALITY)));
                report.setImagePath(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_IMAGE_PATH)));
                report.setTimestamp(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_TIMESTAMP)));
                reports.add(report);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return reports;
    }

    public void updateLiveLocation(double lat, double lng) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ID, 1);
        values.put(COLUMN_LATITUDE, lat);
        values.put(COLUMN_LONGITUDE, lng);
        values.put(COLUMN_TIMESTAMP, System.currentTimeMillis());
        db.replace(TABLE_USER_LOCATION, null, values);
    }

    public android.util.Pair<Double, Double> getLastKnownLocation() {
        String selectQuery = "SELECT * FROM " + TABLE_USER_LOCATION + " WHERE " + COLUMN_ID + " = 1";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);
        android.util.Pair<Double, Double> loc = null;
        if (cursor.moveToFirst()) {
            loc = new android.util.Pair<>(
                    cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_LATITUDE)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_LONGITUDE))
            );
        }
        cursor.close();
        return loc;
    }

}