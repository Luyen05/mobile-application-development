package com.example.truyencuoi;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

public class StoryAdapter extends BaseAdapter {

    Context context;
    List<Story> list;

    public StoryAdapter(Context context, List<Story> list) {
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
                    .inflate(android.R.layout.simple_list_item_1, parent, false);

        ((TextView)v).setText(list.get(i).title);
        return v;
    }
}
