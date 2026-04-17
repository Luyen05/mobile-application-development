package vn.edu.dlu.ctk47.sv2312682;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import vn.edu.dlu.ctk47.sv2312682.R;
import vn.edu.dlu.ctk47.sv2312682.Transaction;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Transaction transaction);
        void onItemLongClick(Transaction transaction);
    }

    private final List<Transaction> list;
    private final OnItemClickListener listener;
    private final NumberFormat formatter;

    public TransactionAdapter(List<Transaction> list, OnItemClickListener listener) {
        this.list = list;
        this.listener = listener;
        this.formatter = NumberFormat.getNumberInstance(new Locale("vi", "VN"));
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_transaction, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Transaction t = list.get(position);

        holder.tvInfo.setText(t.getAccName() + " - " + t.getCatName());
        holder.tvDate.setText(t.getDate());

        String sign = (t.getCatType() == 1) ? "+" : "-";
        String color = (t.getCatType() == 1) ? "#4CAF50" : "#F44336";
        holder.tvAmount.setText(sign + formatter.format(t.getAmount()) + "đ");
        holder.tvAmount.setTextColor(Color.parseColor(color));

        holder.itemView.setOnClickListener(v -> listener.onItemClick(t));
        holder.itemView.setOnLongClickListener(v -> {
            listener.onItemLongClick(t);
            return true;
        });
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvInfo, tvDate, tvAmount;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvInfo   = itemView.findViewById(R.id.tvInfo);
            tvDate   = itemView.findViewById(R.id.tvDate);
            tvAmount = itemView.findViewById(R.id.tvAmount);
        }
    }
}
