package com.example.account;

import android.content.Context;
import android.content.SharedPreferences;
import android.widget.Toast;

public class M001RegisterFragment {
    Context context;
    SQLiteHelper helper;

    public M001RegisterFragment(Context context, SQLiteHelper helper){
        this.context = context;
        this.helper = helper;
    }

    public void register(String mail, String pass, String repass){
        if(mail.isEmpty() || pass.isEmpty() || repass.isEmpty()){
            Toast.makeText(context, "Empty value", Toast.LENGTH_LONG).show();
            return;
        }

//        SharedPreferences pref = context.getSharedPreferences(MainActivity.SAVE_PREF, Context.MODE_PRIVATE);
//
//        String savedPass = pref.getString(mail, null);
//
//        if (savedPass == null){
//            Toast.makeText(context, "Email is not existed!", Toast.LENGTH_SHORT).show();
//            return;
//        }
//
//        if (!pass.equals(savedPass)){
//            Toast.makeText(context, "Password is not correct!", Toast.LENGTH_SHORT).show();
//            return;
//        }
        if (helper.login(mail, pass)){
            Toast.makeText(context, "Login account successfully", Toast.LENGTH_SHORT).show();
        }
        else {
            Toast.makeText(context, "Wrong email or password", Toast.LENGTH_SHORT).show();
        }

        Account account = new Account(mail, pass);
        helper.insert(account);

        SharedPreferences pref = context.getSharedPreferences(MainActivity.SAVE_PREF, Context.MODE_PRIVATE);
        String savedPass = pref.getString(mail, null);
    }
}
