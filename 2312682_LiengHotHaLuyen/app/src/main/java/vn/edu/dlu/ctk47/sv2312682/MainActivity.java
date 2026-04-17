package vn.edu.dlu.ctk47.sv2312682;


import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import vn.edu.dlu.ctk47.sv2312682.TransactionAdapter;
import vn.edu.dlu.ctk47.sv2312682.TransactionDAO;
import vn.edu.dlu.ctk47.sv2312682.Account;
import vn.edu.dlu.ctk47.sv2312682.Category;
import vn.edu.dlu.ctk47.sv2312682.Transaction;

public class MainActivity extends AppCompatActivity {

    // Views - Số dư
    private TextView tvCashBalance, tvBankBalance;

    // Views - Thêm giao dịch
    private EditText etAmount;
    private TextView tvDate;
    private Spinner spinnerAccount, spinnerCategory;
    private Button btnPickDate, btnSave;

    // Views - Lịch sử
    private RecyclerView recyclerView;

    // Data
    private TransactionDAO dao;
    private List<Account> accountList;
    private List<Category> categoryList;
    private List<Transaction> transactionList;
    private TransactionAdapter adapter;

    private String selectedDate = "";
    private final NumberFormat formatter = NumberFormat.getNumberInstance(new Locale("vi", "VN"));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dao = new TransactionDAO(this);
        initViews();
        setDefaultDate();
        loadData();
    }

    private void initViews() {
        tvCashBalance = findViewById(R.id.tvCashBalance);
        tvBankBalance = findViewById(R.id.tvBankBalance);

        etAmount       = findViewById(R.id.etAmount);
        tvDate         = findViewById(R.id.tvDate);
        spinnerAccount  = findViewById(R.id.spinnerAccount);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        btnPickDate    = findViewById(R.id.btnPickDate);
        btnSave        = findViewById(R.id.btnSave);
        recyclerView   = findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        btnPickDate.setOnClickListener(v -> showDatePicker());
        btnSave.setOnClickListener(v -> saveTransaction());
    }

    private void setDefaultDate() {
        Calendar cal = Calendar.getInstance();
        int d = cal.get(Calendar.DAY_OF_MONTH);
        int m = cal.get(Calendar.MONTH) + 1;
        int y = cal.get(Calendar.YEAR);
        selectedDate = String.format("%02d/%02d/%04d", d, m, y);
        tvDate.setText(selectedDate);
    }

    private void showDatePicker() {
        Calendar cal = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    selectedDate = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year);
                    tvDate.setText(selectedDate);
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH));
        dialog.show();
    }

    private void loadData() {
        // Load accounts
        accountList = dao.getAccounts();
        ArrayAdapter<Account> accAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, accountList);
        accAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAccount.setAdapter(accAdapter);

        // Load categories
        categoryList = dao.getCategories();
        ArrayAdapter<Category> catAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, categoryList);
        catAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(catAdapter);

        // Load transactions & balance
        refreshUI();
    }

    private void refreshUI() {
        // Cập nhật số dư
        List<Account> accounts = dao.getAccounts();
        for (Account acc : accounts) {
            if (acc.getAccName().equalsIgnoreCase("Tiền mặt")) {
                tvCashBalance.setText(formatter.format(acc.getBalance()) + "đ");
            } else if (acc.getAccName().equalsIgnoreCase("Ngân hàng")) {
                tvBankBalance.setText(formatter.format(acc.getBalance()) + "đ");
            }
        }

        // Cập nhật danh sách giao dịch
        transactionList = dao.getTransactions();
        adapter = new TransactionAdapter(transactionList, new TransactionAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Transaction transaction) {
                showEditDialog(transaction);
            }

            @Override
            public void onItemLongClick(Transaction transaction) {
                showDeleteConfirm(transaction);
            }
        });
        recyclerView.setAdapter(adapter);
    }

    private void saveTransaction() {
        String amountStr = etAmount.getText().toString().trim();
        if (amountStr.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập số tiền!", Toast.LENGTH_SHORT).show();
            return;
        }
        if (selectedDate.isEmpty()) {
            Toast.makeText(this, "Vui lòng chọn ngày!", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Số tiền không hợp lệ!", Toast.LENGTH_SHORT).show();
            return;
        }

        Account selectedAcc = (Account) spinnerAccount.getSelectedItem();
        Category selectedCat = (Category) spinnerCategory.getSelectedItem();

        if (selectedAcc == null || selectedCat == null) {
            Toast.makeText(this, "Vui lòng chọn tài khoản và danh mục!", Toast.LENGTH_SHORT).show();
            return;
        }

        Transaction t = new Transaction(amount, selectedDate, selectedCat.getCatId(), selectedAcc.getAccId());
        boolean success = dao.insertTransaction(t, selectedCat.getType());

        if (success) {
            Toast.makeText(this, "Lưu giao dịch thành công!", Toast.LENGTH_SHORT).show();
            etAmount.setText("");
            setDefaultDate();
            refreshUI();
        } else {
            Toast.makeText(this, "Lưu thất bại, vui lòng thử lại!", Toast.LENGTH_SHORT).show();
        }
    }

    // ==================== EDIT DIALOG ====================

    private void showEditDialog(Transaction oldTrans) {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_edit_transaction, null);

        EditText etEditAmount    = dialogView.findViewById(R.id.etEditAmount);
        TextView tvEditDate      = dialogView.findViewById(R.id.tvEditDate);
        Button btnEditPickDate   = dialogView.findViewById(R.id.btnEditPickDate);
        Spinner spinnerEditAcc   = dialogView.findViewById(R.id.spinnerEditAccount);
        Spinner spinnerEditCat   = dialogView.findViewById(R.id.spinnerEditCategory);

        // Pre-fill dữ liệu cũ
        etEditAmount.setText(String.valueOf(oldTrans.getAmount()));
        final String[] editDate = {oldTrans.getDate()};
        tvEditDate.setText(editDate[0]);

        // Spinner Account
        List<Account> accs = dao.getAccounts();
        ArrayAdapter<Account> accAd = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, accs);
        accAd.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEditAcc.setAdapter(accAd);
        for (int i = 0; i < accs.size(); i++) {
            if (accs.get(i).getAccId() == oldTrans.getAccId()) {
                spinnerEditAcc.setSelection(i);
                break;
            }
        }

        // Spinner Category
        List<Category> cats = dao.getCategories();
        ArrayAdapter<Category> catAd = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, cats);
        catAd.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEditCat.setAdapter(catAd);
        for (int i = 0; i < cats.size(); i++) {
            if (cats.get(i).getCatId() == oldTrans.getCatId()) {
                spinnerEditCat.setSelection(i);
                break;
            }
        }

        // DatePicker trong dialog
        btnEditPickDate.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this, (view, year, month, day) -> {
                editDate[0] = String.format("%02d/%02d/%04d", day, month + 1, year);
                tvEditDate.setText(editDate[0]);
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
        });

        new AlertDialog.Builder(this)
                .setTitle("Cập nhật giao dịch")
                .setView(dialogView)
                .setPositiveButton("Lưu", (dialog, which) -> {
                    String amtStr = etEditAmount.getText().toString().trim();
                    if (amtStr.isEmpty()) {
                        Toast.makeText(this, "Vui lòng nhập số tiền!", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    double newAmount;
                    try {
                        newAmount = Double.parseDouble(amtStr);
                    } catch (NumberFormatException e) {
                        Toast.makeText(this, "Số tiền không hợp lệ!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    Account newAcc = (Account) spinnerEditAcc.getSelectedItem();
                    Category newCat = (Category) spinnerEditCat.getSelectedItem();

                    Transaction newTrans = new Transaction(
                            newAmount, editDate[0], newCat.getCatId(), newAcc.getAccId());
                    newTrans.setTransId(oldTrans.getTransId());

                    boolean ok = dao.updateTransaction(newTrans, newCat.getType(), oldTrans, oldTrans.getCatType());
                    if (ok) {
                        Toast.makeText(this, "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
                        refreshUI();
                    } else {
                        Toast.makeText(this, "Cập nhật thất bại!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    // ==================== DELETE CONFIRM ====================

    private void showDeleteConfirm(Transaction trans) {
        new AlertDialog.Builder(this)
                .setTitle("Xóa giao dịch")
                .setMessage("Bạn có chắc muốn xóa giao dịch này không?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    boolean ok = dao.deleteTransaction(trans, trans.getCatType());
                    if (ok) {
                        Toast.makeText(this, "Đã xóa giao dịch!", Toast.LENGTH_SHORT).show();
                        refreshUI();
                    } else {
                        Toast.makeText(this, "Xóa thất bại!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }
}
