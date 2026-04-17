package com.example.account;

import android.content.Context;
import android.widget.Toast;

public class M000LoginFragment {
    SQLiteHelper helper;
    Context context;

    public M000LoginFragment(Context context, SQLiteHelper helper){
        this.context = context;
        this.helper = helper;
    }

    private void login(String mail, String pass){
        if (mail.isEmpty() || pass.isEmpty()){
            Toast.makeText(context, "Empty Value", Toast.LENGTH_SHORT).show();
            return;
        }
    }


}
