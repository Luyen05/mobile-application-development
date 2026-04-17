package vn.edu.dlu.ctk47.sv2312682;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "quanlythuchi.db";
    private static final int DB_VERSION = 1;

    // Table names
    public static final String TABLE_CATEGORY    = "Category";
    public static final String TABLE_ACCOUNT     = "Account";
    public static final String TABLE_TRANSACTION = "Transactions";

    // Category columns
    public static final String CAT_ID   = "cat_id";
    public static final String CAT_NAME = "name";
    public static final String CAT_TYPE = "type";

    // Account columns
    public static final String ACC_ID      = "acc_id";
    public static final String ACC_NAME    = "acc_name";
    public static final String ACC_BALANCE = "balance";

    // Transaction columns
    public static final String TRANS_ID     = "trans_id";
    public static final String TRANS_AMOUNT = "amount";
    public static final String TRANS_DATE   = "date";
    public static final String TRANS_CAT_ID = "cat_id";
    public static final String TRANS_ACC_ID = "acc_id";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tạo bảng Category
        db.execSQL("CREATE TABLE " + TABLE_CATEGORY + " (" +
                CAT_ID   + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                CAT_NAME + " TEXT NOT NULL, " +
                CAT_TYPE + " INTEGER NOT NULL)");

        // Tạo bảng Account
        db.execSQL("CREATE TABLE " + TABLE_ACCOUNT + " (" +
                ACC_ID      + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                ACC_NAME    + " TEXT NOT NULL, " +
                ACC_BALANCE + " REAL NOT NULL)");

        // Tạo bảng Transactions
        db.execSQL("CREATE TABLE " + TABLE_TRANSACTION + " (" +
                TRANS_ID     + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                TRANS_AMOUNT + " REAL NOT NULL, " +
                TRANS_DATE   + " TEXT NOT NULL, " +
                TRANS_CAT_ID + " INTEGER, " +
                TRANS_ACC_ID + " INTEGER, " +
                "FOREIGN KEY (" + TRANS_CAT_ID + ") REFERENCES " + TABLE_CATEGORY + "(" + CAT_ID + "), " +
                "FOREIGN KEY (" + TRANS_ACC_ID + ") REFERENCES " + TABLE_ACCOUNT  + "(" + ACC_ID + "))");

        // Chèn dữ liệu danh mục mặc định
        // type = 1: Thu
        db.execSQL("INSERT INTO " + TABLE_CATEGORY + " (name, type) VALUES ('Lương', 1)");
        db.execSQL("INSERT INTO " + TABLE_CATEGORY + " (name, type) VALUES ('Thưởng', 1)");
        // type = 0: Chi
        db.execSQL("INSERT INTO " + TABLE_CATEGORY + " (name, type) VALUES ('Ăn uống', 0)");
        db.execSQL("INSERT INTO " + TABLE_CATEGORY + " (name, type) VALUES ('Tiền nhà', 0)");
        db.execSQL("INSERT INTO " + TABLE_CATEGORY + " (name, type) VALUES ('Di chuyển', 0)");

        // Chèn dữ liệu nguồn tiền mặc định
        db.execSQL("INSERT INTO " + TABLE_ACCOUNT + " (acc_name, balance) VALUES ('Tiền mặt', 5000000)");
        db.execSQL("INSERT INTO " + TABLE_ACCOUNT + " (acc_name, balance) VALUES ('Ngân hàng', 10000000)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TRANSACTION);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CATEGORY);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ACCOUNT);
        onCreate(db);
    }
}
