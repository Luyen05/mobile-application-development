package vn.edu.dlu.ctk47.sv2312682.lab09;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private GameView gameView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gameView = findViewById(R.id.gameView);
        Button btnStart = findViewById(R.id.btnStart);
        Button btnStop  = findViewById(R.id.btnStop);

        btnStart.setOnClickListener(v -> gameView.startRace());
        btnStop.setOnClickListener(v  -> gameView.stopRace());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        gameView.stopRace(); // tránh memory leak
    }
}