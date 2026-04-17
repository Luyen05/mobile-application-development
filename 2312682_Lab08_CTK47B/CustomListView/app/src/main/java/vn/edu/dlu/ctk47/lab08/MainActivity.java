package vn.edu.dlu.ctk47.lab08;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView lvFood;
    ArrayList<Food> list;
    FoodAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lvFood = findViewById(R.id.lvFood);

        // Dữ liệu mẫu
        list = new ArrayList<>();
        list.add(new Food(R.drawable.hamburger,
                "Hamburger", "Bánh mì kẹp thịt tròn", "12,000đ"));
        list.add(new Food(R.drawable.banhmi,
                "Bánh mì", "Bánh mì kẹp thịt", "10,000đ"));
        list.add(new Food(R.drawable.banhbao,
                "Bánh bao", "Bánh bao nhân thịt, trứng", "12,000đ"));
        list.add(new Food(R.drawable.banhu,
                "Bánh ú", "Bánh ú dùng cho tết, lễ", "5,000đ"));
        list.add(new Food(R.drawable.banhgio_chay,
                "Bánh giò chay", "Bánh giò chay bằng nếp hoặc tẻ", "6,000đ"));
        list.add(new Food(R.drawable.banhgio_thit,
                "Bánh giò nhân thịt", "Bánh giò nếp, tẻ có nhân thịt", "8,000đ"));

        adapter = new FoodAdapter(this, list,
                new FoodAdapter.OnFoodActionListener() {
                    @Override
                    public void onEdit(int position) {
                        showEditDialog(position);
                    }

                    @Override
                    public void onDelete(int position) {
                        showDeleteDialog(position);
                    }
                });

        lvFood.setAdapter(adapter);
    }

    // ============ MENU ============
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_add) {
            showAddDialog();
            return true;
        } else if (id == R.id.menu_exit) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // ============ DIALOG THÊM ============
    private void showAddDialog() {
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_food, null);
        final EditText edtName  = dialogView.findViewById(R.id.edtName);
        final EditText edtDesc  = dialogView.findViewById(R.id.edtDesc);
        final EditText edtPrice = dialogView.findViewById(R.id.edtPrice);

        new AlertDialog.Builder(this)
                .setTitle("Thêm món ăn")
                .setView(dialogView)
                .setPositiveButton("Thêm", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String name  = edtName.getText().toString().trim();
                        String desc  = edtDesc.getText().toString().trim();
                        String price = edtPrice.getText().toString().trim();

                        if (name.isEmpty()) {
                            Toast.makeText(MainActivity.this,
                                    "Vui lòng nhập tên món!", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        // Dùng ảnh mặc định khi thêm mới
                        list.add(new Food(R.drawable.hamburger, name, desc, price));
                        adapter.notifyDataSetChanged();
                        Toast.makeText(MainActivity.this,
                                "Đã thêm: " + name, Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    // ============ DIALOG SỬA ============
    private void showEditDialog(final int position) {
        Food food = list.get(position);

        View dialogView = getLayoutInflater().inflate(R.layout.dialog_food, null);
        final EditText edtName  = dialogView.findViewById(R.id.edtName);
        final EditText edtDesc  = dialogView.findViewById(R.id.edtDesc);
        final EditText edtPrice = dialogView.findViewById(R.id.edtPrice);

        // Điền sẵn dữ liệu hiện tại
        edtName.setText(food.name);
        edtDesc.setText(food.description);
        edtPrice.setText(food.price);

        new AlertDialog.Builder(this)
                .setTitle("Sửa món ăn")
                .setView(dialogView)
                .setPositiveButton("Lưu", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String name  = edtName.getText().toString().trim();
                        String desc  = edtDesc.getText().toString().trim();
                        String price = edtPrice.getText().toString().trim();

                        if (name.isEmpty()) {
                            Toast.makeText(MainActivity.this,
                                    "Vui lòng nhập tên món!", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        Food f = list.get(position);
                        f.name        = name;
                        f.description = desc;
                        f.price       = price;

                        adapter.notifyDataSetChanged();
                        Toast.makeText(MainActivity.this,
                                "Đã sửa: " + name, Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    // ============ DIALOG XÓA ============
    private void showDeleteDialog(final int position) {
        Food food = list.get(position);

        new AlertDialog.Builder(this)
                .setTitle("Xóa món ăn")
                .setMessage("Bạn có chắc muốn xóa \"" + food.name + "\" không?")
                .setPositiveButton("Xóa", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String name = list.get(position).name;
                        list.remove(position);
                        adapter.notifyDataSetChanged();
                        Toast.makeText(MainActivity.this,
                                "Đã xóa: " + name, Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }
}