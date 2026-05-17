package com.example.gramakhata;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class CustomerAdapter extends RecyclerView.Adapter<CustomerAdapter.CustomerViewHolder> {

    private List<Customer> customerList = new ArrayList<>();
    private OnCustomerClickListener listener;

    public interface OnCustomerClickListener {
        void onGiveClick(Customer customer);
        void onTakeClick(Customer customer);
        void onRemindClick(Customer customer);
    }

    public void setOnCustomerClickListener(OnCustomerClickListener listener) {
        this.listener = listener;
    }

    public void setCustomers(List<Customer> customers) {
        this.customerList = customers;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CustomerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_row, parent, false);
        return new CustomerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CustomerViewHolder holder, int position) {
        Customer current = customerList.get(position);
        holder.nameText.setText(current.getName());
        
        double balance = current.getBalance();
        if (balance >= 0) {
            holder.balanceText.setText("Net Due: ₹ " + balance);
            holder.balanceText.setTextColor(holder.itemView.getContext().getResources().getColor(android.R.color.holo_red_dark));
        } else {
            holder.balanceText.setText("Advance: ₹ " + Math.abs(balance));
            holder.balanceText.setTextColor(holder.itemView.getContext().getResources().getColor(android.R.color.holo_green_dark));
        }

        holder.btnGive.setOnClickListener(v -> {
            if (listener != null) listener.onGiveClick(current);
        });

        holder.btnTake.setOnClickListener(v -> {
            if (listener != null) listener.onTakeClick(current);
        });

        holder.btnRemind.setOnClickListener(v -> {
            if (listener != null) listener.onRemindClick(current);
        });
    }

    @Override
    public int getItemCount() {
        return customerList.size();
    }

    class CustomerViewHolder extends RecyclerView.ViewHolder {
        private TextView nameText;
        private TextView balanceText;
        private Button btnGive;
        private Button btnTake;
        private View btnRemind;

        public CustomerViewHolder(@NonNull View itemView) {
            super(itemView);
            nameText = itemView.findViewById(R.id.textCustomerName);
            balanceText = itemView.findViewById(R.id.textBalance);
            btnGive = itemView.findViewById(R.id.btnGive);
            btnTake = itemView.findViewById(R.id.btnTake);
            btnRemind = itemView.findViewById(R.id.btnRemind);
        }
    }
}