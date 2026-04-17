package com.example.truyencuoi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

public class CategoryFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_category, container, false);
        GridView gv = v.findViewById(R.id.lvCategory);

        ArrayList<Category> list = new ArrayList<>();
        list.add(new Category("Gia đình", R.drawable.gia_dinh));
        list.add(new Category("Học sinh", R.drawable.hoc_sinh));
        list.add(new Category("Công sở", R.drawable.cong_so));
        list.add(new Category("Cười 18+", R.drawable.cuoi_18));

        CategoryAdapter adapter = new CategoryAdapter(getContext(), list);
        gv.setAdapter(adapter);

        gv.setOnItemClickListener((p, view, pos, id) -> {
            ((MainActivity)getActivity()).openStoryList(list.get(pos).name);
        });

        return v;
    }
}
