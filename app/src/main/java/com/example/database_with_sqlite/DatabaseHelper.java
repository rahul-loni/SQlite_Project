package com.example.database_with_sqlite;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DatabaseName="student.db";
    public static final String TableName="student_table";
    public static final String COL1="id";
    public static final String COL2="name";
    public static final String COL3="description";
    public static final String COL4="marks";
    public static final String Image_URI="image_uri";
    public DatabaseHelper(Context context) {
        super(context, DatabaseName, null, 1);
    }

    public static final String TABLE_CREATE=
            "CREATE TABLE " + TableName + " (" +
                    COL1 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COL2 + " TEXT NOT NULL, " +
                    COL3 + " TEXT, " +
                    COL4 + " REAL, " +
                    Image_URI + " TEXT" +
                    ");";

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
    sqLiteDatabase.execSQL(TABLE_CREATE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TableName);
        onCreate(sqLiteDatabase);
    }
    public boolean insertData(StudentModel studentModel){
     SQLiteDatabase db=this.getWritableDatabase();
        ContentValues contentValues=new ContentValues();
        contentValues.put(COL1,"id");
        contentValues.put(COL2,"name");
        contentValues.put(COL3,"description");
        contentValues.put(COL4,"marks");
        contentValues.put(Image_URI,"image_uri");
     long result=db.insert(TableName,null,contentValues);
     db.close();
     if (result==-1){
         return  false;
     }else {
         return true;
     }
    }
    }

