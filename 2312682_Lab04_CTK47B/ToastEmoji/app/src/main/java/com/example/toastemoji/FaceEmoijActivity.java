package com.example.toastemoji;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class FaceEmoijActivity extends Fragment implements View.OnClickListener {
    private static final int[] ids = {R.id.iv_face1, R.id.iv_face2, R.id.iv_face3,
            R.id.iv_face4, R.id.iv_face5, R.id.iv_face6};
    private Context mContext;
    private ImageView imgResult;
    private Button btnRandom;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.m001_frg_face_emoij, container, false);
        btnRandom = rootView.findViewById(R.id.btn_random);
        imgResult = rootView.findViewById(R.id.img_result);
        btnRandom.setOnClickListener(this);
        initViews(rootView);
        return rootView;
    }
    @Override
    public void onAttach(@NonNull Context context) {
        mContext = context;
        super.onAttach(context);
    }
    private void initViews(View v) {
        for (int id : ids) {
            ImageView img = v.findViewById(id);
            img.setOnClickListener(this);
        }
    }
    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_random) {

            java.util.Random random = new java.util.Random();
            int index = random.nextInt(ids.length);

            imgResult.setImageResource(ids[index]);

        } else {

            ImageView ivFace = (ImageView) v;
            showToast(ivFace.getDrawable());
        }
    }
    private void showToast(Drawable drawable) {
        Toast toast = new Toast(mContext);
        ImageView ivEmoij = new ImageView(mContext);
        ivEmoij.setImageDrawable(drawable);
        toast.setView(ivEmoij);
        toast.show();
    }
}
