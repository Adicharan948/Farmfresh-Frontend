package com.example.farmfresh;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private final List<Order> orders;
    private final OnOrderClickListener listener;

    public interface OnOrderClickListener {
        void onOrderClick(Order order);
    }

    public OrderAdapter(List<Order> orders, OnOrderClickListener listener) {
        this.orders = orders;
        this.listener = listener;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orders.get(position);
        holder.bind(order, listener);
    }

    @Override
    public int getItemCount() {
        return orders.size();
    }

    static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView orderIdText, dateText, fromText, itemsText, totalAmountText, statusText;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            orderIdText = itemView.findViewById(R.id.order_id_text);
            dateText = itemView.findViewById(R.id.date_text);
            fromText = itemView.findViewById(R.id.from_text);
            itemsText = itemView.findViewById(R.id.items_text);
            totalAmountText = itemView.findViewById(R.id.total_amount_text);
            statusText = itemView.findViewById(R.id.status_text);
        }

        public void bind(final Order order, final OnOrderClickListener listener) {
            orderIdText.setText(order.getOrderNumber());
            dateText.setText(order.getDate());
            fromText.setText("From: " + order.getCustomerName());
            itemsText.setText(order.getItemCount());
            totalAmountText.setText(order.getTotal());
            statusText.setText(order.getStatus());

            switch (order.getStatus()) {
                case "Pending":
                    statusText.setBackgroundResource(R.drawable.bg_order_pending);
                    statusText.setTextColor(Color.parseColor("#FFA000"));
                    break;
                case "Confirmed":
                    statusText.setBackgroundResource(R.drawable.bg_order_confirmed);
                    statusText.setTextColor(Color.parseColor("#388E3C"));
                    break;
                case "Delivered":
                    statusText.setBackgroundResource(R.drawable.bg_order_delivered);
                    statusText.setTextColor(Color.parseColor("#1976D2"));
                    break;
            }

            itemView.setOnClickListener(v -> listener.onOrderClick(order));
        }
    }
}
