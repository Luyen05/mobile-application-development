package vn.edu.dlu.ctk47.sv2312682;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

import vn.edu.dlu.ctk47.sv2312682.Account;
import vn.edu.dlu.ctk47.sv2312682.Category;
import vn.edu.dlu.ctk47.sv2312682.Transaction;

public class TransactionDAO {

    private final DatabaseHelper helper;

    public TransactionDAO(Context context) {
        helper = new DatabaseHelper(context);
    }

    // ===================== ACCOUNT =====================

    public List<Account> getAccounts() {
        List<Account> list = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = db.query(DatabaseHelper.TABLE_ACCOUNT,
                null, null, null, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                Account acc = new Account();
                acc.setAccId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.ACC_ID)));
                acc.setAccName(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.ACC_NAME)));
                acc.setBalance(cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.ACC_BALANCE)));
                list.add(acc);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    public double getTotalBalance() {
        SQLiteDatabase db = helper.getReadableDatabase();
        double total = 0;
        Cursor cursor = db.rawQuery(
                "SELECT SUM(" + DatabaseHelper.ACC_BALANCE + ") FROM " + DatabaseHelper.TABLE_ACCOUNT,
                null);
        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();
        db.close();
        return total;
    }

    // ===================== CATEGORY =====================

    public List<Category> getCategories() {
        List<Category> list = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = db.query(DatabaseHelper.TABLE_CATEGORY,
                null, null, null, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                Category cat = new Category();
                cat.setCatId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.CAT_ID)));
                cat.setName(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.CAT_NAME)));
                cat.setType(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.CAT_TYPE)));
                list.add(cat);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    // ===================== TRANSACTION =====================

    public List<Transaction> getTransactions() {
        List<Transaction> list = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        String sql = "SELECT t." + DatabaseHelper.TRANS_ID +
                ", t." + DatabaseHelper.TRANS_AMOUNT +
                ", t." + DatabaseHelper.TRANS_DATE +
                ", t." + DatabaseHelper.TRANS_CAT_ID +
                ", t." + DatabaseHelper.TRANS_ACC_ID +
                ", c." + DatabaseHelper.CAT_NAME + " AS cat_name" +
                ", c." + DatabaseHelper.CAT_TYPE + " AS cat_type" +
                ", a." + DatabaseHelper.ACC_NAME + " AS acc_name" +
                " FROM " + DatabaseHelper.TABLE_TRANSACTION + " t" +
                " JOIN " + DatabaseHelper.TABLE_CATEGORY + " c ON t." + DatabaseHelper.TRANS_CAT_ID + " = c." + DatabaseHelper.CAT_ID +
                " JOIN " + DatabaseHelper.TABLE_ACCOUNT + " a ON t." + DatabaseHelper.TRANS_ACC_ID + " = a." + DatabaseHelper.ACC_ID +
                " ORDER BY t." + DatabaseHelper.TRANS_ID + " DESC";

        Cursor cursor = db.rawQuery(sql, null);
        if (cursor.moveToFirst()) {
            do {
                Transaction t = new Transaction();
                t.setTransId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TRANS_ID)));
                t.setAmount(cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.TRANS_AMOUNT)));
                t.setDate(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.TRANS_DATE)));
                t.setCatId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TRANS_CAT_ID)));
                t.setAccId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TRANS_ACC_ID)));
                t.setCatName(cursor.getString(cursor.getColumnIndexOrThrow("cat_name")));
                t.setCatType(cursor.getInt(cursor.getColumnIndexOrThrow("cat_type")));
                t.setAccName(cursor.getString(cursor.getColumnIndexOrThrow("acc_name")));
                list.add(t);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    public Transaction getTransactionById(int transId) {
        SQLiteDatabase db = helper.getReadableDatabase();
        String sql = "SELECT t." + DatabaseHelper.TRANS_ID +
                ", t." + DatabaseHelper.TRANS_AMOUNT +
                ", t." + DatabaseHelper.TRANS_DATE +
                ", t." + DatabaseHelper.TRANS_CAT_ID +
                ", t." + DatabaseHelper.TRANS_ACC_ID +
                ", c." + DatabaseHelper.CAT_NAME + " AS cat_name" +
                ", c." + DatabaseHelper.CAT_TYPE + " AS cat_type" +
                ", a." + DatabaseHelper.ACC_NAME + " AS acc_name" +
                " FROM " + DatabaseHelper.TABLE_TRANSACTION + " t" +
                " JOIN " + DatabaseHelper.TABLE_CATEGORY + " c ON t." + DatabaseHelper.TRANS_CAT_ID + " = c." + DatabaseHelper.CAT_ID +
                " JOIN " + DatabaseHelper.TABLE_ACCOUNT + " a ON t." + DatabaseHelper.TRANS_ACC_ID + " = a." + DatabaseHelper.ACC_ID +
                " WHERE t." + DatabaseHelper.TRANS_ID + " = ?";
        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(transId)});
        Transaction t = null;
        if (cursor.moveToFirst()) {
            t = new Transaction();
            t.setTransId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TRANS_ID)));
            t.setAmount(cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.TRANS_AMOUNT)));
            t.setDate(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.TRANS_DATE)));
            t.setCatId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TRANS_CAT_ID)));
            t.setAccId(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TRANS_ACC_ID)));
            t.setCatName(cursor.getString(cursor.getColumnIndexOrThrow("cat_name")));
            t.setCatType(cursor.getInt(cursor.getColumnIndexOrThrow("cat_type")));
            t.setAccName(cursor.getString(cursor.getColumnIndexOrThrow("acc_name")));
        }
        cursor.close();
        db.close();
        return t;
    }

    /**
     * Thêm giao dịch mới và cập nhật số dư tài khoản
     * type=1 (Thu): cộng balance, type=0 (Chi): trừ balance
     */
    public boolean insertTransaction(Transaction trans, int catType) {
        SQLiteDatabase db = helper.getWritableDatabase();
        db.beginTransaction();
        try {
            // Chèn giao dịch
            ContentValues cv = new ContentValues();
            cv.put(DatabaseHelper.TRANS_AMOUNT, trans.getAmount());
            cv.put(DatabaseHelper.TRANS_DATE, trans.getDate());
            cv.put(DatabaseHelper.TRANS_CAT_ID, trans.getCatId());
            cv.put(DatabaseHelper.TRANS_ACC_ID, trans.getAccId());
            long result = db.insert(DatabaseHelper.TABLE_TRANSACTION, null, cv);
            if (result == -1) return false;

            // Cập nhật balance
            double delta = (catType == 1) ? trans.getAmount() : -trans.getAmount();
            db.execSQL("UPDATE " + DatabaseHelper.TABLE_ACCOUNT +
                            " SET " + DatabaseHelper.ACC_BALANCE + " = " + DatabaseHelper.ACC_BALANCE + " + ?" +
                            " WHERE " + DatabaseHelper.ACC_ID + " = ?",
                    new Object[]{delta, trans.getAccId()});

            db.setTransactionSuccessful();
            return true;
        } finally {
            db.endTransaction();
            db.close();
        }
    }
    /**
     * Cập nhật giao dịch: hoàn lại balance cũ, rồi áp balance mới
     */
    public boolean updateTransaction(Transaction newTrans, int newCatType,
                                     Transaction oldTrans, int oldCatType) {
        SQLiteDatabase db = helper.getWritableDatabase();
        db.beginTransaction();
        try {
            // Hoàn lại số dư cũ
            double revert = (oldCatType == 1) ? -oldTrans.getAmount() : oldTrans.getAmount();
            db.execSQL("UPDATE " + DatabaseHelper.TABLE_ACCOUNT +
                            " SET " + DatabaseHelper.ACC_BALANCE + " = " + DatabaseHelper.ACC_BALANCE + " + ?" +
                            " WHERE " + DatabaseHelper.ACC_ID + " = ?",
                    new Object[]{revert, oldTrans.getAccId()});

            // Áp số dư mới
            double apply = (newCatType == 1) ? newTrans.getAmount() : -newTrans.getAmount();
            db.execSQL("UPDATE " + DatabaseHelper.TABLE_ACCOUNT +
                            " SET " + DatabaseHelper.ACC_BALANCE + " = " + DatabaseHelper.ACC_BALANCE + " + ?" +
                            " WHERE " + DatabaseHelper.ACC_ID + " = ?",
                    new Object[]{apply, newTrans.getAccId()});

            // Cập nhật bản ghi
            ContentValues cv = new ContentValues();
            cv.put(DatabaseHelper.TRANS_AMOUNT, newTrans.getAmount());
            cv.put(DatabaseHelper.TRANS_DATE,   newTrans.getDate());
            cv.put(DatabaseHelper.TRANS_CAT_ID, newTrans.getCatId());
            cv.put(DatabaseHelper.TRANS_ACC_ID, newTrans.getAccId());
            int rows = db.update(DatabaseHelper.TABLE_TRANSACTION, cv,
                    DatabaseHelper.TRANS_ID + " = ?",
                    new String[]{String.valueOf(newTrans.getTransId())});

            if (rows == 0) return false;
            db.setTransactionSuccessful();
            return true;
        } finally {
            db.endTransaction();
            db.close();
        }
    }

    /**
     * Xóa giao dịch và hoàn lại số dư
     */
    public boolean deleteTransaction(Transaction trans, int catType) {
        SQLiteDatabase db = helper.getWritableDatabase();
        db.beginTransaction();
        try {
            // Hoàn lại số dư
            double revert = (catType == 1) ? -trans.getAmount() : trans.getAmount();
            db.execSQL("UPDATE " + DatabaseHelper.TABLE_ACCOUNT +
                            " SET " + DatabaseHelper.ACC_BALANCE + " = " + DatabaseHelper.ACC_BALANCE + " + ?" +
                            " WHERE " + DatabaseHelper.ACC_ID + " = ?",
                    new Object[]{revert, trans.getAccId()});

            // Xóa bản ghi
            int rows = db.delete(DatabaseHelper.TABLE_TRANSACTION,
                    DatabaseHelper.TRANS_ID + " = ?",
                    new String[]{String.valueOf(trans.getTransId())});

            if (rows == 0) return false;
            db.setTransactionSuccessful();
            return true;
        } finally {
            db.endTransaction();
            db.close();
        }
    }
}

