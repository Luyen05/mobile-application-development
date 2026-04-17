package vn.edu.dlu.ctk47.sv2312682.lab09;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class MyCanvas extends View {

    public static int color = Color.YELLOW;

    public MyCanvas(Context context) {
        super(context, null);
    }

    public MyCanvas(Context context, AttributeSet attrs) {
        super(context, attrs, 0);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // Vẽ nền
        canvas.drawColor(color);

        // Vẽ chữ
        drawText(canvas, "Lieng Hot Ha Luyen"); // đổi thành tên bạn

        // Vẽ hình chữ nhật
        drawRect(canvas);
    }

    // ── Vẽ chữ xoay vòng ──────────────────────────────────────
    private void drawText(Canvas canvas, String mMessage) {
        int viewWidth  = getWidth();
        int viewHeight = getHeight();
        canvas.translate(viewWidth / 2f, viewHeight / 2f);

        Paint mPaint = new Paint();
        mPaint.setColor(Color.RED);
        mPaint.setTextSize(60f);

        for (int i = 0; i < 10; i++) {
            canvas.drawText(mMessage, 0, 0, mPaint);
            canvas.rotate(36);
        }
    }

    // ── Vẽ hình chữ nhật đứng (biểu đồ cột đơn giản) ─────────
    private void drawRect(Canvas canvas) {
        int pos        = 10;
        int viewWidth  = getWidth();
        int viewHeight = getHeight();
        Paint mPaint   = new Paint();

        mPaint.setColor(Color.BLUE);
        canvas.drawRect(pos, viewHeight / 2f,
                pos + viewWidth / 5f, viewHeight, mPaint);

        mPaint.setColor(Color.RED);
        canvas.drawRect(pos * 2 + viewWidth / 5f, viewHeight / 2f - 100,
                (pos + viewWidth / 5f) * 2, viewHeight, mPaint);
    }
}