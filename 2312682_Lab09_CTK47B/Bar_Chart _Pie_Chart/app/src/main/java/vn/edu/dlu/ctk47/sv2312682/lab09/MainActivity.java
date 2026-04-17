package vn.edu.dlu.ctk47.sv2312682.lab09;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText    edtValues   = findViewById(R.id.edtValues);
        RadioGroup  rgChartType = findViewById(R.id.rgChartType);
        Button      btnDraw     = findViewById(R.id.btnDrawChart);
        ChartCanvas chartCanvas = findViewById(R.id.chartCanvas);

        btnDraw.setOnClickListener(v -> {
            String input = edtValues.getText().toString().trim();
            if (input.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập giá trị!", Toast.LENGTH_SHORT).show();
                return;
            }

            String[] parts = input.split(",");
            float[]  vals  = new float[parts.length];
            try {
                for (int i = 0; i < parts.length; i++)
                    vals[i] = Float.parseFloat(parts[i].trim());
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Giá trị không hợp lệ!", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedId = rgChartType.getCheckedRadioButtonId();
            ChartCanvas.ChartType type = (selectedId == R.id.rbPie)
                    ? ChartCanvas.ChartType.PIE
                    : ChartCanvas.ChartType.BAR;

            chartCanvas.draw(type, vals);
        });
    }
}