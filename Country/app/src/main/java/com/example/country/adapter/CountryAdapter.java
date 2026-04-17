package com.example.country.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.country.R;
import com.example.country.model.Country;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class CountryAdapter extends BaseAdapter {
    private Context context;
    private List<Country> countryList;
    private LayoutInflater inflater;

    public CountryAdapter(Context context, List<Country> countryList) {
        this.context = context;
        this.countryList = countryList;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return countryList != null ? countryList.size() : 0;
    }

    @Override
    public Object getItem(int position) {
        return countryList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_country, parent, false);
            holder = new ViewHolder();
            holder.imgFlag = convertView.findViewById(R.id.imgFlag);
            holder.tvName = convertView.findViewById(R.id.txtName);
            holder.tvPopulation = convertView.findViewById(R.id.txtPopulation);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Country country = countryList.get(position);

        holder.imgFlag.setImageResource(country.getFlagResId());
        holder.tvName.setText(country.getName());

        // Format dân số với dấu phẩy
        String formattedPopulation = NumberFormat.getNumberInstance(Locale.US)
                .format(country.getPopulation());
        holder.tvPopulation.setText(formattedPopulation);

        return convertView;
    }

    static class ViewHolder {
        ImageView imgFlag;
        TextView tvName;
        TextView tvPopulation;
    }

    public void updateList(List<Country> newList) {
        this.countryList = newList;
        notifyDataSetChanged();
    }
}