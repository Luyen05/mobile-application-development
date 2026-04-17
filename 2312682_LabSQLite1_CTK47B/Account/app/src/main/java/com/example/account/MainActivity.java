package com.example.account;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    public static final String SAVE_PREF = "save_pref";
    SQLiteHelper helper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initialDB();
        gotoLoginScreen();
    }

    private void initialDB(){
        helper = new SQLiteHelper(this);
        helper.openDB();
        helper.createTable();
    }

    private void gotoLoginScreen(){
        setContentView(R.layout.m000_frg_login);

        TextView tvRegister = findViewById(R.id.tv_register);
        tvRegister.setOnClickListener(v-> showRegister());
    }

    private void showRegister(){
        setContentView(R.layout.m001_frg_register);

        EditText email = findViewById(R.id.edt_email);
        EditText pass = findViewById(R.id.edt_pass);
        EditText repass = findViewById(R.id.edt_re_pass);

        M001RegisterFragment register = new M001RegisterFragment(this, helper);

        findViewById(R.id.tv_register).setOnClickListener(v->
                register.register(
                        email.getText().toString(),
                        pass.getText().toString(),
                        repass.getText().toString()
                )
        );
    }
}