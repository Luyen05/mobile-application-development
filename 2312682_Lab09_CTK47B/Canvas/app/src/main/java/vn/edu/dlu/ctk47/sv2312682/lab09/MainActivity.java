package vn.edu.dlu.ctk47.sv2312682.lab09;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    MyCanvas canvas;
    Button button;
    int[] colors = {Color.RED, Color.GREEN, Color.GRAY,
            Color.YELLOW, Color.CYAN, Color.WHITE};
    Random rd = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        canvas = findViewById(R.id.myCanvas);
        Button btnDraw = findViewById(R.id.btnDraw);

        btnDraw.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int colorIndex = rd.nextInt(colors.length);
                MyCanvas.color = colors[colorIndex];
                canvas.invalidate(); // vẽ lại
            }
        });
    }
}