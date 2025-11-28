package com.example.registrodesuperheroes;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DbHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "superheroes.db";
    public static final int DATABASE_VERSION = 3;

    // organizar columnas
    public static final class SuperheroEntry {
        public static final String TABLE_NAME = "superheroes";
        public static final String COLUMN_ID = "id";
        public static final String COLUMN_NAME = "name";
        public static final String COLUMN_ALTER_EGO = "alter_ego";
        public static final String COLUMN_BIO = "bio";
        public static final String COLUMN_POWER = "power";
        public static final String COLUMN_IMAGE = "image";
    }

    public static final class UserEntry {
        public static final String TABLE_NAME = "users";
        public static final String COLUMN_ID = "id";
        public static final String COLUMN_EMAIL = "email";
        public static final String COLUMN_PASSWORD = "password";
    }

    // crear tablas
    private static final String SQL_CREATE_SUPERHERO_TABLE =
            "CREATE TABLE " + SuperheroEntry.TABLE_NAME + " (" +
                    SuperheroEntry.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                    SuperheroEntry.COLUMN_NAME + " TEXT NOT NULL," +
                    SuperheroEntry.COLUMN_ALTER_EGO + " TEXT," +
                    SuperheroEntry.COLUMN_BIO + " TEXT," +
                    SuperheroEntry.COLUMN_POWER + " REAL NOT NULL," +
                    SuperheroEntry.COLUMN_IMAGE + " BLOB)";

    private static final String SQL_CREATE_USER_TABLE =
            "CREATE TABLE " + UserEntry.TABLE_NAME + " (" +
                    UserEntry.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                    UserEntry.COLUMN_EMAIL + " TEXT NOT NULL UNIQUE," +
                    UserEntry.COLUMN_PASSWORD + " TEXT NOT NULL)";

    public DbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE_SUPERHERO_TABLE);
        db.execSQL(SQL_CREATE_USER_TABLE);
        ContentValues values = new ContentValues();
        values.put(UserEntry.COLUMN_EMAIL, "test@test.com");
        values.put(UserEntry.COLUMN_PASSWORD, "1234");
        db.insert(UserEntry.TABLE_NAME, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + SuperheroEntry.TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + UserEntry.TABLE_NAME);
        onCreate(db);
    }

    public boolean validarUsuario(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {UserEntry.COLUMN_ID};
        String selection = UserEntry.COLUMN_EMAIL + " = ?" + " AND " + UserEntry.COLUMN_PASSWORD + " = ?";
        String[] selectionArgs = {email, password};
        Cursor cursor = db.query(UserEntry.TABLE_NAME, columns, selection, selectionArgs, null, null, null);
        int count = cursor.getCount();
        cursor.close();
        db.close();
        return count > 0;
    }

    public List<Superhero> getAllSuperheroes() {
        List<Superhero> superheroList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(
                SuperheroEntry.TABLE_NAME, null, null, null, null, null,
                SuperheroEntry.COLUMN_NAME + " ASC"
        );

        while(cursor.moveToNext()) {
            int nameColIndex = cursor.getColumnIndex(SuperheroEntry.COLUMN_NAME);
            int alterEgoColIndex = cursor.getColumnIndex(SuperheroEntry.COLUMN_ALTER_EGO);
            int bioColIndex = cursor.getColumnIndex(SuperheroEntry.COLUMN_BIO);
            int powerColIndex = cursor.getColumnIndex(SuperheroEntry.COLUMN_POWER);
            int imageColIndex = cursor.getColumnIndex(SuperheroEntry.COLUMN_IMAGE);

            if(nameColIndex != -1 && alterEgoColIndex != -1 && bioColIndex != -1 && powerColIndex != -1 && imageColIndex != -1) {
                String name = cursor.getString(nameColIndex);
                String alterEgo = cursor.getString(alterEgoColIndex);
                String bio = cursor.getString(bioColIndex);
                float power = cursor.getFloat(powerColIndex);
                byte[] image = cursor.getBlob(imageColIndex);
                superheroList.add(new Superhero(name, alterEgo, bio, power, image));
            }
        }
        cursor.close();
        db.close();
        return superheroList;
    }

    // Nuevo método para borrar un superhéroe
    public boolean deleteSuperhero(String name) {
        SQLiteDatabase db = this.getWritableDatabase();
        String selection = SuperheroEntry.COLUMN_NAME + " = ?";
        String[] selectionArgs = { name };
        int deletedRows = db.delete(SuperheroEntry.TABLE_NAME, selection, selectionArgs);
        db.close();
        return deletedRows > 0;
    }
}
