package com.example.country;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;

import com.example.country.adapter.CountryAdapter;
import com.example.country.model.Country;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private GridView gridView;
    private CountryAdapter adapter;
    private List<Country> countryList;
    private List<Country> filteredList;
    private SQLiteHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gridView = findViewById(R.id.gridView);
        dbHelper = new SQLiteHelper(this);

        // Khởi tạo dữ liệu mẫu (chỉ chạy lần đầu)
        initSampleData();

        // Load dữ liệu từ database
        loadCountries();

        // Xử lý click vào item -> Mở EditCountryActivity
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Country country = filteredList.get(position);
                Intent intent = new Intent(MainActivity.this, EditCountryActivity.class);
                intent.putExtra("country", country);
                startActivity(intent);
            }
        });

        // Xử lý long click để xóa
        gridView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                Country country = filteredList.get(position);
                showDeleteConfirmDialog(country);
                return true;
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Reload dữ liệu khi quay lại từ EditCountryActivity
        loadCountries();
    }

    private void initSampleData() {
        if (dbHelper.getCountryCount() == 0) {
            // Thêm dữ liệu mẫu
            dbHelper.insertCountry("Vietnam", 98000000, R.drawable.vietnam);
            dbHelper.insertCountry("United States", 332000000, R.drawable.america);
            dbHelper.insertCountry("Russia", 142000000, R.drawable.russia);
            dbHelper.insertCountry("Australia", 23766305, R.drawable.australia);
            dbHelper.insertCountry("Japan", 126788677, R.drawable.japan);
        }
    }

    private void loadCountries() {
        countryList = dbHelper.getAllCountries();
        filteredList = new ArrayList<>(countryList);

        if (adapter == null) {
            adapter = new CountryAdapter(this, filteredList);
            gridView.setAdapter(adapter);
        } else {
            adapter.updateList(filteredList);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);

        // Xử lý tìm kiếm
        MenuItem searchItem = menu.findItem(R.id.action_search);
        SearchView searchView = (SearchView) searchItem.getActionView();

        if (searchView != null) {
            searchView.setQueryHint("Tìm kiếm quốc gia...");
            searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                @Override
                public boolean onQueryTextSubmit(String query) {
                    return false;
                }

                @Override
                public boolean onQueryTextChange(String newText) {
                    filterCountries(newText);
                    return true;
                }
            });
        }

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_add) {
            showAddDialog();
            return true;
        } else if (id == R.id.action_delete_all) {
            showDeleteAllConfirmDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void showAddDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = LayoutInflater.from(this).inflate(R.layout.toast_country, null);

        EditText edtName = dialogView.findViewById(R.id.edtName);
        EditText edtPopulation = dialogView.findViewById(R.id.edtPopulation);

        builder.setView(dialogView)
                .setTitle("Thêm quốc gia mới")
                .setPositiveButton("Thêm", (dialog, which) -> {
                    String name = edtName.getText().toString().trim();
                    String populationStr = edtPopulation.getText().toString().trim();

                    if (name.isEmpty() || populationStr.isEmpty()) {
                        Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (dbHelper.isCountryExists(name)) {
                        Toast.makeText(this, "Quốc gia đã tồn tại!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    try {
                        long population = Long.parseLong(populationStr);

                        // Chọn flag mặc định dựa trên tên
                        int flagResId = getFlagResourceByName(name);

                        long result = dbHelper.insertCountry(name, population, flagResId);

                        if (result != -1) {
                            Toast.makeText(this, "Thêm thành công!", Toast.LENGTH_SHORT).show();
                            loadCountries();
                        } else {
                            Toast.makeText(this, "Thêm thất bại!", Toast.LENGTH_SHORT).show();
                        }
                    } catch (NumberFormatException e) {
                        Toast.makeText(this, "Dân số không hợp lệ!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    private void showDeleteConfirmDialog(Country country) {
        new AlertDialog.Builder(this)
                .setTitle("Xác nhận xóa")
                .setMessage("Bạn có chắc muốn xóa " + country.getName() + "?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    int result = dbHelper.deleteCountry(country.getName());
                    if (result > 0) {
                        Toast.makeText(this, "Đã xóa " + country.getName() + "!", Toast.LENGTH_SHORT).show();
                        loadCountries();
                    } else {
                        Toast.makeText(this, "Xóa thất bại!", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    private void showDeleteAllConfirmDialog() {
        if (countryList.isEmpty()) {
            Toast.makeText(this, "Danh sách đang trống!", Toast.LENGTH_SHORT).show();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Xác nhận xóa tất cả")
                .setMessage("Bạn có chắc muốn xóa tất cả " + countryList.size() + " quốc gia?")
                .setPositiveButton("Xóa tất cả", (dialog, which) -> {
                    dbHelper.deleteAllCountries();
                    Toast.makeText(this, "Đã xóa tất cả!", Toast.LENGTH_SHORT).show();
                    loadCountries();
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    private void filterCountries(String query) {
        filteredList.clear();

        if (query.isEmpty()) {
            filteredList.addAll(countryList);
        } else {
            String lowerQuery = query.toLowerCase();
            for (Country country : countryList) {
                if (country.getName().toLowerCase().contains(lowerQuery)) {
                    filteredList.add(country);
                }
            }
        }

        adapter.notifyDataSetChanged();

        if (filteredList.isEmpty() && !query.isEmpty()) {
            Toast.makeText(this, "Không tìm thấy kết quả", Toast.LENGTH_SHORT).show();
        }
    }

    // Hàm helper để lấy flag resource dựa trên tên quốc gia
    private int getFlagResourceByName(String countryName) {
        String lowerName = countryName.toLowerCase();

        if (lowerName.contains("vietnam") || lowerName.contains("việt nam")) {
            return R.drawable.vietnam;
        } else if (lowerName.contains("america") || lowerName.contains("united states") || lowerName.contains("usa")) {
            return R.drawable.america;
        } else if (lowerName.contains("russia")) {
            return R.drawable.russia;
        } else if (lowerName.contains("australia")) {
            return R.drawable.australia;
        } else if (lowerName.contains("japan") || lowerName.contains("nhật")) {
            return R.drawable.japan;
        } else {
            // Flag mặc định
            return R.drawable.ic_launcher_foreground;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}