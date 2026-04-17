package vn.edu.dlu.ctk47.lab08;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class MyGridViewAdapter extends BaseAdapter {

    Context context;
    ArrayList<Country> list;

    public MyGridViewAdapter(Context context, ArrayList<Country> list) {
        this.context = context;
        this.list    = list;
    }

    @Override
    public int getCount() { return list.size(); }

    @Override
    public Object getItem(int position) { return list.get(position); }

    @Override
    public long getItemId(int position) { return 0; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = View.inflate(context, R.layout.grid_item, null);

        Country country = (Country) getItem(position);

        ImageView imgFlag = view.findViewById(R.id.imgFlag);
        imgFlag.setImageResource(country.flag);

        TextView txtName = view.findViewById(R.id.txtCountryName);
        txtName.setText(country.name);

        TextView txtPop = view.findViewById(R.id.txtPopulation);
        txtPop.setText(country.population);

        return view;
    }
}