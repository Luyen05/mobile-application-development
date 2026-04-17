package vn.edu.dlu.ctk47.custombutton;

import androidx.appcompat.app.AppCompatActivity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    // Khai báo button
    Button btnColoredSelector, btnRoundShape, btnGradient, btnSelectorShape;
    Button btnEmojiLeft, btnEmojiRight;
    Button btnToast, btnDialog;

    // Trạng thái toggle — đặt ở đây, NGOÀI onCreate
    boolean isColoredRed = false;
    boolean isSelectorOval = false;
    int emojiLeftCount = 0;
    int emojiRightCount = 0;
    String[] emojis = {"😊", "😂", "😎", "😍", "🥳", "😜"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnColoredSelector = findViewById(R.id.btnColoredSelector);
        btnRoundShape      = findViewById(R.id.btnRoundShape);
        btnGradient        = findViewById(R.id.btnGradient);
        btnSelectorShape   = findViewById(R.id.btnSelectorShape);
        btnEmojiLeft       = findViewById(R.id.btnEmojiLeft);
        btnEmojiRight      = findViewById(R.id.btnEmojiRight);
        btnToast           = findViewById(R.id.btnToast);
        btnDialog          = findViewById(R.id.btnDialog);

        // COLORED SELECTOR: toggle đỏ / về ban đầu
        btnColoredSelector.setOnClickListener(v -> {
            if (!isColoredRed) {
                android.graphics.drawable.GradientDrawable red = new android.graphics.drawable.GradientDrawable();
                red.setShape(android.graphics.drawable.GradientDrawable.RECTANGLE);
                red.setColor(android.graphics.Color.RED);
                red.setCornerRadius(8f);
                btnColoredSelector.setBackground(red);
                isColoredRed = true;
            } else {
                btnColoredSelector.setBackgroundResource(R.drawable.btn_colored_selector);
                isColoredRed = false;
            }
        });

        // ROUND SHAPE: toggle bo góc nhiều / về ban đầu
        btnRoundShape.setOnClickListener(v -> {
            showToastSimple("Round Shape được nhấn!");
        });
        // COLORED SELECTOR toggle
        btnColoredSelector.setOnClickListener(v -> {
            if (!isColoredRed) {
                android.graphics.drawable.GradientDrawable red = new android.graphics.drawable.GradientDrawable();
                red.setShape(android.graphics.drawable.GradientDrawable.RECTANGLE);
                red.setColor(android.graphics.Color.RED);
                red.setCornerRadius(8f);
                btnColoredSelector.setBackground(red);
                // Xóa tint để màu hiển thị đúng
                btnColoredSelector.setBackgroundTintList(null);
                isColoredRed = true;
            } else {
                btnColoredSelector.setBackgroundResource(R.drawable.btn_colored_selector);
                btnColoredSelector.setBackgroundTintList(null);
                isColoredRed = false;
            }
        });

// SELECTOR SHAPE toggle
        btnSelectorShape.setOnClickListener(v -> {
            if (!isSelectorOval) {
                android.graphics.drawable.GradientDrawable ovalRed = new android.graphics.drawable.GradientDrawable();
                ovalRed.setShape(android.graphics.drawable.GradientDrawable.OVAL);
                ovalRed.setColor(android.graphics.Color.RED);
                btnSelectorShape.setBackground(ovalRed);
                btnSelectorShape.setBackgroundTintList(null);
                isSelectorOval = true;
            } else {
                btnSelectorShape.setBackgroundResource(R.drawable.btn_selector_shape);
                btnSelectorShape.setBackgroundTintList(null);
                isSelectorOval = false;
            }
        });

        // SHAPE WITH GRADIENT: toggle gradient / về ban đầu
        btnGradient.setOnClickListener(v -> {
            showToastSimple("Gradient được nhấn!");
        });

        // SELECTOR SHAPE: toggle oval đỏ / về ban đầu
        btnSelectorShape.setOnClickListener(v -> {
            if (!isSelectorOval) {
                android.graphics.drawable.GradientDrawable ovalRed = new android.graphics.drawable.GradientDrawable();
                ovalRed.setShape(android.graphics.drawable.GradientDrawable.OVAL);
                ovalRed.setColor(android.graphics.Color.RED);
                btnSelectorShape.setBackground(ovalRed);
                isSelectorOval = true;
            } else {
                btnSelectorShape.setBackgroundResource(R.drawable.btn_selector_shape);
                isSelectorOval = false;
            }
        });

        // EMOJI TRÁI: đổi emoji xoay vòng
        btnEmojiLeft.setOnClickListener(v -> {
            emojiLeftCount++;
            btnEmojiLeft.setText(emojis[emojiLeftCount % emojis.length]);
        });

        // EMOJI PHẢI: đổi emoji xoay vòng
        btnEmojiRight.setOnClickListener(v -> {
            emojiRightCount++;
            btnEmojiRight.setText(emojis[emojiRightCount % emojis.length]);
        });

        // TOAST
        btnToast.setOnClickListener(v -> showCustomToast());

        // DIALOG
        btnDialog.setOnClickListener(v -> showCustomDialog());
    }

    private void showToastSimple(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void showCustomToast() {
        LayoutInflater inflater = getLayoutInflater();
        View toastView = inflater.inflate(R.layout.layout_custom_toast, null);
        TextView tvMsg = toastView.findViewById(R.id.tvToastMessage);
        tvMsg.setText("Custom Toast, made by Luyen - 2312682");
        Toast toast = new Toast(getApplicationContext());
        toast.setDuration(Toast.LENGTH_LONG);
        toast.setView(toastView);
        toast.setGravity(Gravity.CENTER, 0, 0);
        toast.show();
    }

    private void showCustomDialog() {
        LayoutInflater inflater = LayoutInflater.from(this);
        View dialogView = inflater.inflate(R.layout.layout_custom_dialog, null);

        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(dialogView);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);

            // Set kích thước dialog chiếm 90% chiều rộng màn hình
            dialog.getWindow().setLayout(
                    (int) (getResources().getDisplayMetrics().widthPixels * 0.90),
                    android.view.ViewGroup.LayoutParams.WRAP_CONTENT
            );
        }

        EditText etUsername = dialogView.findViewById(R.id.etUsername);
        EditText etPassword = dialogView.findViewById(R.id.etPassword);
        Button btnOk        = dialogView.findViewById(R.id.btnDialogOk);
        Button btnCancel    = dialogView.findViewById(R.id.btnDialogCancel);

        btnOk.setOnClickListener(v -> {
            String user = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();
            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Đăng nhập: " + user, Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            }
        });

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        dialog.show();

        // Gọi setLayout SAU show() mới có hiệu lực
        dialog.getWindow().setLayout(
                (int) (getResources().getDisplayMetrics().widthPixels * 0.90),
                android.view.ViewGroup.LayoutParams.WRAP_CONTENT
        );
    }
}