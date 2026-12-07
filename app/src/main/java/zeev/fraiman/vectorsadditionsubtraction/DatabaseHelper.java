package zeev.fraiman.vectorsadditionsubtraction;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "vectors.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_NAME = "records";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_X1 = "x1";
    public static final String COLUMN_Y1 = "y1";
    public static final String COLUMN_X2 = "x2";
    public static final String COLUMN_Y2 = "y2";
    public static final String COLUMN_OP = "operation";
    public static final String COLUMN_RX = "resultX";
    public static final String COLUMN_RY = "resultY";
    public static final String COLUMN_LEN = "length";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_X1 + " REAL,"
                + COLUMN_Y1 + " REAL,"
                + COLUMN_X2 + " REAL,"
                + COLUMN_Y2 + " REAL,"
                + COLUMN_OP + " TEXT,"
                + COLUMN_RX + " REAL,"
                + COLUMN_RY + " REAL,"
                + COLUMN_LEN + " REAL" + ")";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public long insertRecord(float x1, float y1, float x2, float y2, String op, float rx, float ry, double len) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_X1, x1);
        values.put(COLUMN_Y1, y1);
        values.put(COLUMN_X2, x2);
        values.put(COLUMN_Y2, y2);
        values.put(COLUMN_OP, op);
        values.put(COLUMN_RX, rx);
        values.put(COLUMN_RY, ry);
        values.put(COLUMN_LEN, len);
        long id = db.insert(TABLE_NAME, null, values);
        db.close();
        return id;
    }

    public long restoreRecord(@NonNull VectorRecord record) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ID, record.getId());
        values.put(COLUMN_X1, record.getX1());
        values.put(COLUMN_Y1, record.getY1());
        values.put(COLUMN_X2, record.getX2());
        values.put(COLUMN_Y2, record.getY2());
        values.put(COLUMN_OP, record.getOperation());
        values.put(COLUMN_RX, record.getResultX());
        values.put(COLUMN_RY, record.getResultY());
        values.put(COLUMN_LEN, record.getLength());
        long id = db.insertWithOnConflict(TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_REPLACE);
        db.close();
        return id;
    }

    public int deleteRecord(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_NAME, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    public void clearAllRecords() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, null, null);
        db.close();
    }

    @NonNull
    public List<VectorRecord> getAllRecords() {
        return getRecordsByOperation(null);
    }

    @NonNull
    public List<VectorRecord> getRecordsByOperation(@Nullable String operationFilter) {
        List<VectorRecord> records = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor;
        if (operationFilter == null || operationFilter.isEmpty()) {
            cursor = db.rawQuery(
                    "SELECT * FROM " + TABLE_NAME + " ORDER BY " + COLUMN_ID + " DESC",
                    null
            );
        } else {
            cursor = db.rawQuery(
                    "SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_OP + " = ? ORDER BY " + COLUMN_ID + " DESC",
                    new String[]{operationFilter}
            );
        }

        if (cursor.moveToFirst()) {
            do {
                VectorRecord record = new VectorRecord(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                        cursor.getFloat(cursor.getColumnIndexOrThrow(COLUMN_X1)),
                        cursor.getFloat(cursor.getColumnIndexOrThrow(COLUMN_Y1)),
                        cursor.getFloat(cursor.getColumnIndexOrThrow(COLUMN_X2)),
                        cursor.getFloat(cursor.getColumnIndexOrThrow(COLUMN_Y2)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OP)),
                        cursor.getFloat(cursor.getColumnIndexOrThrow(COLUMN_RX)),
                        cursor.getFloat(cursor.getColumnIndexOrThrow(COLUMN_RY)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_LEN))
                );
                records.add(record);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return records;
    }
}
