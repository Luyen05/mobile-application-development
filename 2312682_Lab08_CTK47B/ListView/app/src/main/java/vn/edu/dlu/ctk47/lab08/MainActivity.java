package vn.edu.dlu.ctk47.lab08;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // Bước 8: 3 mảng dữ liệu
    String[] titles   = new String[]{"Android", "iOS", "Window Phone"};
    String[] contents = new String[]{
            "Đây là hệ điều hành Android",
            "Đây là hệ điều hành iOS",
            "Đây là hệ điều hành Window Phone"
    };
    int[] imgs = new int[]{
            R.drawable.android,
            R.drawable.ios,
            R.drawable.windows_mobile
    };

    ListView lvMain;
    TextView txtDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lvMain     = findViewById(R.id.lvMain);
        txtDisplay = findViewById(R.id.txtDisplay);

        // Bước 9: Tạo ArrayList<Product> và dùng MyListViewAdapter
        ArrayList<Product> list = new ArrayList<>();
        for (int i = 0; i < titles.length; i++) {
            list.add(new Product(imgs[i], titles[i], contents[i]));
        }
        MyListViewAdapter adapter = new MyListViewAdapter(list);
        lvMain.setAdapter(adapter);

        // Bước 10: Click vào item → hiển thị tên ở txtDisplay
        lvMain.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view,
                                    int position, long id) {
                txtDisplay.setText("Bạn chọn: " + titles[position]);
            }
        });
    }
}