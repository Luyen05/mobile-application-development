package com.example.truyencuoi;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Hiển thị Splash khi mở app
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, new M000SplashFrg())
                .commit();
    }

    // Mở danh sách truyện theo loại
    public void openStoryList(String category) {
        StoryListFragment f = new StoryListFragment();
        Bundle b = new Bundle();
        b.putString("category", category);
        f.setArguments(b);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, f)
                .addToBackStack(null)
                .commit();
    }

    // Mở chi tiết truyện
    public void openDetail(Story s) {
        DetailFragment f = new DetailFragment();
        Bundle b = new Bundle();
        b.putString("title", s.title);
        b.putString("content", s.content);
        f.setArguments(b);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, f)
                .addToBackStack(null)
                .commit();
    }
}
