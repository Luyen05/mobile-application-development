package com.example.truyencuoi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class DetailFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_detail, container, false);

        TextView tvTitle = v.findViewById(R.id.txtTitle);
        TextView tvContent = v.findViewById(R.id.txtContent);

        Bundle b = getArguments();
        tvTitle.setText(b.getString("title"));
        tvContent.setText(b.getString("content"));

        return v;
    }
}
