package com.example.country;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.country.model.Country;

public class EditCountryActivity extends AppCompatActivity {

    private ImageView imgFlag;
    private EditText edtName, edtPopulation;
    private Button btnSave, btnCancel;

    private Country country;
    private SQLiteHelper dbHelper;
    private String originalName; // Lưu tên gốc để update

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_country);

        // Ánh xạ views
        imgFlag = findViewById(R.id.imgFlag);
        edtName = findViewById(R.id.edtName);
        edtPopulation = findViewById(R.id.edtPopulation);
        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);

        dbHelper = new SQLiteHelper(this);

        // Nhận dữ liệu từ Intent
        country = getIntent().getParcelableExtra("country");

        if (country != null) {
            originalName = country.getName();
            displayCountryInfo();
        }

        // Xử lý nút Lưu
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveCountry();
            }
        });

        // Xử lý nút Hủy
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void displayCountryInfo() {
        imgFlag.setImageResource(country.getFlagResId());
        edtName.setText(country.getName());
        edtPopulation.setText(String.valueOf(country.getPopulation()));

        // Set title
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Chi tiết: " + country.getName());
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    private void saveCountry() {
        String newName = edtName.getText().toString().trim();
        String populationStr = edtPopulation.getText().toString().trim();

        // Validate
        if (newName.isEmpty()) {
            edtName.setError("Vui lòng nhập tên quốc gia");
            edtName.requestFocus();
            return;
        }

        if (populationStr.isEmpty()) {
            edtPopulation.setError("Vui lòng nhập dân số");
            edtPopulation.requestFocus();
            return;
        }

        try {
            long newPopulation = Long.parseLong(populationStr);

            if (newPopulation <= 0) {
                edtPopulation.setError("Dân số phải lớn hơn 0");
                edtPopulation.requestFocus();
                return;
            }

            // Kiểm tra tên mới đã tồn tại chưa (nếu tên thay đổi)
            if (!newName.equals(originalName) && dbHelper.isCountryExists(newName)) {
                edtName.setError("Tên quốc gia đã tồn tại");
                edtName.requestFocus();
                return;
            }

            // Cập nhật
            Country updatedCountry = new Country(country.getFlagResId(), newName, newPopulation);
            int result = dbHelper.updateCountry(originalName, updatedCountry);

            if (result > 0) {
                Toast.makeText(this, "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Cập nhật thất bại!", Toast.LENGTH_SHORT).show();
            }

        } catch (NumberFormatException e) {
            edtPopulation.setError("Dân số không hợp lệ");
            edtPopulation.requestFocus();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}