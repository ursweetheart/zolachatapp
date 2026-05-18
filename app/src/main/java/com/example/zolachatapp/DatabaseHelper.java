package com.example.zolachatapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "SachDB";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_SACH = "Sach";

    private static final String COLUMN_ID = "id";
    private static final String COLUMN_MA_SACH = "maSach";
    private static final String COLUMN_TEN_SACH = "tenSach";
    private static final String COLUMN_GIA_BAN = "giaBan";
    private static final String COLUMN_SO_LUONG = "soLuong";
    private static final String COLUMN_LOAI = "loai";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_SACH + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_MA_SACH + " TEXT, " +
                COLUMN_TEN_SACH + " TEXT, " +
                COLUMN_GIA_BAN + " REAL, " +
                COLUMN_SO_LUONG + " INTEGER, " +
                COLUMN_LOAI + " INTEGER)";
        db.execSQL(createTable);

        // A=64, B=15. SQLite tự động tạo mã sách theo yêu cầu
        String createTrigger = "CREATE TRIGGER set_maSach AFTER INSERT ON " + TABLE_SACH + " " +
                "BEGIN " +
                "UPDATE " + TABLE_SACH + " SET " + COLUMN_MA_SACH + " = 'BK' || (64 + (NEW.id - 1) * 15) WHERE id = NEW.id; " +
                "END;";
        db.execSQL(createTrigger);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SACH);
        onCreate(db);
    }

    // Thêm sách mới
    public void addSach(Sach sach) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        // Không truyền maSach vào vì đã có trigger tự tạo
        values.put(COLUMN_TEN_SACH, sach.getTenSach());
        values.put(COLUMN_GIA_BAN, sach.getGiaBan());
        values.put(COLUMN_SO_LUONG, sach.getSoLuong());
        values.put(COLUMN_LOAI, sach.getLoai());
        db.insert(TABLE_SACH, null, values);
        db.close();
    }

    // Lấy toàn bộ sách
    public List<Sach> getAllSach() {
        List<Sach> list = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SACH;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Sach sach = new Sach(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getFloat(3),
                        cursor.getInt(4),
                        cursor.getInt(5)
                );
                list.add(sach);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    // Sửa sách
    public int updateSach(Sach sach) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TEN_SACH, sach.getTenSach());
        values.put(COLUMN_GIA_BAN, sach.getGiaBan());
        values.put(COLUMN_SO_LUONG, sach.getSoLuong());
        // Giữ nguyên loai hoặc cập nhật nếu cần, ở đây giữ nguyên theo đề thi
        values.put(COLUMN_LOAI, sach.getLoai());

        return db.update(TABLE_SACH, values, COLUMN_ID + " = ?",
                new String[]{String.valueOf(sach.getId())});
    }

    // Xóa sách
    public void deleteSach(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_SACH, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }
}
