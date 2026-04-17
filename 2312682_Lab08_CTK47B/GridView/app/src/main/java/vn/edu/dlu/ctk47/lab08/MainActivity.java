package vn.edu.dlu.ctk47.lab08;

import android.os.Bundle;
import android.widget.GridView;
import android.widget.Toast;
import android.widget.AdapterView;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    GridView gvMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gvMain = findViewById(R.id.gvMain);

        // Dữ liệu quốc gia
        ArrayList<Country> list = new ArrayList<>();
        list.add(new Country(R.drawable.vietnam,    "Vietnam",       "98000000"));
        list.add(new Country(R.drawable.us,         "United States", "320000000"));
        list.add(new Country(R.drawable.russia,     "Russia",        "142000000"));
        list.add(new Country(R.drawable.australia,  "Australia",     "23766305"));
        list.add(new Country(R.drawable.japan,      "Japan",         "126788677"));

        MyGridViewAdapter adapter = new MyGridViewAdapter(this, list);
        gvMain.setAdapter(adapter);

        // Click vào ô → Toast tên quốc gia
        gvMain.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view,
                                    int position, long id) {
                Country c = list.get(position);
                Toast.makeText(MainActivity.this,
                        "Bạn chọn: " + c.name,
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}