package vn.edu.dlu.ctk47.lab08;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class FoodAdapter extends BaseAdapter {

    Context context;
    ArrayList<Food> list;
    OnFoodActionListener listener;

    // Interface callback cho sửa/xóa
    public interface OnFoodActionListener {
        void onEdit(int position);
        void onDelete(int position);
    }

    public FoodAdapter(Context context, ArrayList<Food> list,
                       OnFoodActionListener listener) {
        this.context  = context;
        this.list     = list;
        this.listener = listener;
    }

    @Override
    public int getCount() { return list.size(); }

    @Override
    public Object getItem(int position) { return list.get(position); }

    @Override
    public long getItemId(int position) { return 0; }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        View view = View.inflate(context, R.layout.row_food, null);

        Food food = (Food) getItem(position);

        ImageView imgFood = view.findViewById(R.id.imgFood);
        imgFood.setImageResource(food.image);

        TextView txtName = view.findViewById(R.id.txtFoodName);
        txtName.setText(food.name);

        TextView txtDesc = view.findViewById(R.id.txtFoodDesc);
        txtDesc.setText(food.description);

        TextView txtPrice = view.findViewById(R.id.txtFoodPrice);
        txtPrice.setText("Giá: " + food.price);

        ImageButton btnEdit = view.findViewById(R.id.btnEdit);
        btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onEdit(position);
            }
        });

        ImageButton btnDelete = view.findViewById(R.id.btnDelete);
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onDelete(position);
            }
        });

        return view;
    }
}