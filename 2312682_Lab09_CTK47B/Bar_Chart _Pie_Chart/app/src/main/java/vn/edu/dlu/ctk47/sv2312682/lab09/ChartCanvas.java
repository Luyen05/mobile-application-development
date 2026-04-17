package vn.edu.dlu.ctk47.sv2312682.lab09;

import android.content.Context;
import android.graphics.*;
import android.util.AttributeSet;
import android.view.View;

public class ChartCanvas extends View {

    public enum ChartType { BAR, PIE }

    private ChartType chartType = ChartType.BAR;
    private float[] values = {};
    private int[]   colors = {
            Color.parseColor("#5B86E5"),
            Color.parseColor("#36D1DC"),
            Color.parseColor("#FF6B6B"),
            Color.parseColor("#FFD93D"),
            Color.parseColor("#6BCB77"),
            Color.parseColor("#845EC2"),
    };

    public ChartCanvas(Context context, AttributeSet attrs) {
        super(context, attrs, 0);
    }

    public void draw(ChartType type, float[] vals) {
        this.chartType = type;
        this.values    = vals;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(Color.WHITE);
        if (values == null || values.length == 0) return;

        if (chartType == ChartType.BAR) drawBarChart(canvas);
        else                             drawPieChart(canvas);
    }

    // ── BAR CHART ──────────────────────────────────────────────
    private void drawBarChart(Canvas canvas) {
        int    w       = getWidth();
        int    h       = getHeight();
        int    n       = values.length;
        int    padding = 60;
        float  max     = 0;
        for (float v : values) if (v > max) max = v;

        float barW   = (w - padding * 2f) / (n * 2f);
        float scaleH = (h - padding * 2f) / max;

        Paint barPaint  = new Paint(Paint.ANTI_ALIAS_FLAG);
        Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.BLACK);
        textPaint.setTextSize(36f);
        textPaint.setTextAlign(Paint.Align.CENTER);

        // vẽ trục Y
        Paint axisPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        axisPaint.setColor(Color.DKGRAY);
        axisPaint.setStrokeWidth(3f);
        canvas.drawLine(padding, padding, padding, h - padding, axisPaint);
        canvas.drawLine(padding, h - padding, w - padding, h - padding, axisPaint);

        for (int i = 0; i < n; i++) {
            barPaint.setColor(colors[i % colors.length]);
            float left   = padding + i * 2 * barW + barW / 2f;
            float top    = h - padding - values[i] * scaleH;
            float right  = left + barW;
            float bottom = h - padding;

            canvas.drawRect(left, top, right, bottom, barPaint);

            // nhãn giá trị trên cột
            canvas.drawText(String.valueOf((int) values[i]),
                    left + barW / 2f, top - 8, textPaint);
        }
    }

    // ── PIE CHART ──────────────────────────────────────────────
    private void drawPieChart(Canvas canvas) {
        int   w       = getWidth();
        int   h       = getHeight();
        int   padding = 60;
        float total   = 0;
        for (float v : values) total += v;

        RectF oval = new RectF(padding, padding, w - padding, h - padding - 80);

        Paint piePaint  = new Paint(Paint.ANTI_ALIAS_FLAG);
        Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setTextSize(30f);
        textPaint.setColor(Color.BLACK);

        float startAngle = -90f;
        float legendY    = h - 60f;
        float legendX    = 20f;

        for (int i = 0; i < values.length; i++) {
            float sweep = (values[i] / total) * 360f;
            piePaint.setColor(colors[i % colors.length]);

            canvas.drawArc(oval, startAngle, sweep, true, piePaint);

            // Vẽ % label ở giữa slice
            float midAngle = (float) Math.toRadians(startAngle + sweep / 2f);
            float cx = oval.centerX() + oval.width()  / 4f * (float) Math.cos(midAngle);
            float cy = oval.centerY() + oval.height() / 4f * (float) Math.sin(midAngle);
            textPaint.setColor(Color.WHITE);
            textPaint.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(String.format("%.1f%%", values[i] / total * 100), cx, cy, textPaint);

            // Legend
            Paint lgPaint = new Paint();
            lgPaint.setColor(colors[i % colors.length]);
            canvas.drawRect(legendX, legendY - 25, legendX + 40, legendY, lgPaint);
            textPaint.setColor(Color.BLACK);
            textPaint.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(String.valueOf((int) values[i]), legendX + 48, legendY, textPaint);

            legendX    += 120;
            startAngle += sweep;
        }
    }
}