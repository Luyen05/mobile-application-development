package vn.edu.dlu.ctk47.sv2312682.lab09;

import android.content.Context;
import android.graphics.*;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import java.util.Random;

public class GameView extends View {

    private static final int RACER_COUNT = 4;
    private static final String[] NAMES  = {"Thỏ", "Rùa", "Gấu", "Cáo"};

    private float[] racerX;
    private final int[] racerColors = {
            Color.RED, Color.BLUE, Color.GREEN, Color.MAGENTA
    };

    private boolean running = false;
    private int     winner  = -1; // chỉ số người thắng

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Random  rd      = new Random();

    public GameView(Context context, AttributeSet attrs) {
        super(context, attrs, 0);
    }

    public void startRace() {
        racerX  = new float[RACER_COUNT];
        winner  = -1;
        running = true;
        handler.post(runnable);
    }

    public void stopRace() {
        running = false;
        handler.removeCallbacks(runnable);
    }

    private final Runnable runnable = new Runnable() {
        @Override
        public void run() {
            if (!running) return;

            float finishLine = getWidth() - 100f;

            for (int i = 0; i < RACER_COUNT; i++) {
                racerX[i] += rd.nextInt(18) + 3; // bước chạy ngẫu nhiên

                if (racerX[i] >= finishLine && winner == -1) {
                    winner  = i;
                    running = false; // dừng khi có người về đích
                }
            }

            invalidate();
            if (running) handler.postDelayed(this, 80);
        }
    };

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (racerX == null) return;

        int   w    = getWidth();
        int   h    = getHeight();
        float lane = h / (float)(RACER_COUNT + 1);

        // Nền
        canvas.drawColor(Color.parseColor("#FFFDE7"));

        Paint axisPaint  = new Paint(Paint.ANTI_ALIAS_FLAG);
        Paint racerPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        Paint textPaint  = new Paint(Paint.ANTI_ALIAS_FLAG);

        // Vạch xuất phát
        axisPaint.setColor(Color.GRAY);
        axisPaint.setStrokeWidth(3f);
        canvas.drawLine(60, 0, 60, h, axisPaint);

        // Vạch đích
        axisPaint.setColor(Color.BLACK);
        axisPaint.setStrokeWidth(5f);
        canvas.drawLine(w - 80, 0, w - 80, h, axisPaint);

        textPaint.setTextSize(28f);
        textPaint.setTextAlign(Paint.Align.CENTER);

        for (int i = 0; i < RACER_COUNT; i++) {
            float cy = lane * (i + 1);

            // Đường đua
            axisPaint.setColor(Color.LTGRAY);
            axisPaint.setStrokeWidth(2f);
            canvas.drawLine(60, cy, w - 80, cy, axisPaint);

            // Tên tay đua (bên trái)
            textPaint.setColor(racerColors[i]);
            canvas.drawText(NAMES[i], 30, cy + 10, textPaint);

            // Hình tròn tay đua
            float cx = Math.min(60 + racerX[i], w - 80);
            racerPaint.setColor(racerColors[i]);
            canvas.drawCircle(cx, cy, 30, racerPaint);

            // Số thứ tự trên nhân vật
            textPaint.setColor(Color.WHITE);
            canvas.drawText(String.valueOf(i + 1), cx, cy + 10, textPaint);
        }

        // Thông báo người thắng
        if (winner != -1) {
            Paint winPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
            winPaint.setColor(Color.parseColor("#CC000000"));
            canvas.drawRect(0, h / 2f - 80, w, h / 2f + 80, winPaint);

            textPaint.setColor(Color.YELLOW);
            textPaint.setTextSize(60f);
            textPaint.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(
                    NAMES[winner] + " về đích! 🏆",
                    w / 2f, h / 2f + 20, textPaint);
        }
    }
}