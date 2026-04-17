package vn.edu.dlu.ctk47.seekbarrgbcmy;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    SeekBar seekR, seekG, seekB;
    TextView tvR, tvG, tvB;
    View viewRGB, viewCMY;

    int r = 0, g = 0, b = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        seekR = findViewById(R.id.seekR);
        seekG = findViewById(R.id.seekG);
        seekB = findViewById(R.id.seekB);
        tvR   = findViewById(R.id.tvR);
        tvG   = findViewById(R.id.tvG);
        tvB   = findViewById(R.id.tvB);
        viewRGB = findViewById(R.id.viewRGB);
        viewCMY = findViewById(R.id.viewCMY);

        SeekBar.OnSeekBarChangeListener listener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // Lấy giá trị RGB hiện tại
                r = seekR.getProgress();
                g = seekG.getProgress();
                b = seekB.getProgress();

                // Cập nhật label
                tvR.setText("R = " + r);
                tvG.setText("G = " + g);
                tvB.setText("B = " + b);

                // Cập nhật màu RGB
                viewRGB.setBackgroundColor(Color.rgb(r, g, b));

                // Tính CMY = bù của RGB
                int c = 255 - r;
                int m = 255 - g;
                int y = 255 - b;

                // Cập nhật màu CMY
                viewCMY.setBackgroundColor(Color.rgb(c, m, y));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        };

        // Gán listener cho cả 3 SeekBar
        seekR.setOnSeekBarChangeListener(listener);
        seekG.setOnSeekBarChangeListener(listener);
        seekB.setOnSeekBarChangeListener(listener);
    }
}