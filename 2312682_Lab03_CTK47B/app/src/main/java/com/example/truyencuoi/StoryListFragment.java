package com.example.truyencuoi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

public class StoryListFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_story_list, container, false);
        String category = getArguments().getString("category");

        ArrayList<Story> list = new ArrayList<>();
        list.add(new Story("Cười 1", "Nội dung truyện cười 1", category));
        list.add(new Story("Cười 2", "Nội dung truyện cười 2", category));

        ListView lv = v.findViewById(R.id.lvStory);
        StoryAdapter adapter = new StoryAdapter(getContext(), list);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener((p, view, pos, id) -> {
            ((MainActivity)getActivity()).openDetail(list.get(pos));
        });

        return v;
    }
}
