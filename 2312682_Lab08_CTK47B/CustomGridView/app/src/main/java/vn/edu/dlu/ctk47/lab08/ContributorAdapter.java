package vn.edu.dlu.ctk47.lab08;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class ContributorAdapter extends BaseAdapter {

    Context context;
    ArrayList<Contributor> list;

    public ContributorAdapter(Context context, ArrayList<Contributor> list) {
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
        View view = View.inflate(context, R.layout.grid_contributor, null);

        Contributor c = (Contributor) getItem(position);

        ImageView imgAvatar = view.findViewById(R.id.imgAvatar);
        imgAvatar.setImageResource(c.avatar);

        TextView txtUsername = view.findViewById(R.id.txtUsername);
        txtUsername.setText(c.username);

        TextView txtScore = view.findViewById(R.id.txtScore);
        txtScore.setText(c.score);

        return view;
    }
}