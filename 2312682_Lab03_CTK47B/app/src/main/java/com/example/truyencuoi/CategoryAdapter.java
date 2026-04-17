package com.example.truyencuoi;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;

public class CategoryAdapter extends BaseAdapter {

    Context context;
    List<Category> list;

    public CategoryAdapter(Context context, List<Category> list) {
        this.context = context;
        this.list = list;
    }

    @Override public int getCount() { return list.size(); }
    @Override public Object getItem(int i) { return list.get(i); }
    @Override public long getItemId(int i) { return i; }

    @Override
    public View getView(int i, View v, ViewGroup parent) {
        if (v == null)
            v = LayoutInflater.from(context)
                    .inflate(R.layout.item_category, parent, false);

        ImageView img = v.findViewById(R.id.imgCategory);
        TextView tv = v.findViewById(R.id.txtCategory);

        Category c = list.get(i);
        img.setImageResource(c.icon);
        tv.setText(c.name);

        return v;
    }
}
