package com.example.farmfresh.model;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.farmfresh.R;

import java.util.List;

public class CouponAdapter extends RecyclerView.Adapter<CouponAdapter.ViewHolder> {

    private final Context context;
    private final List<Coupon> couponList;

    public CouponAdapter(Context context, List<Coupon> couponList) {
        this.context = context;
        this.couponList = couponList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.coupon_item_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Coupon coupon = couponList.get(position);
        holder.couponCodeTextView.setText(coupon.getCode());
        holder.couponDescriptionTextView.setText(coupon.getDescription());
        holder.saveAmountTextView.setText("Save ₹ " + coupon.getSaveAmount());
    }

    @Override
    public int getItemCount() {
        return couponList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView couponIcon;
        TextView couponCodeTextView, couponDescriptionTextView, saveAmountTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            couponIcon = itemView.findViewById(R.id.coupon_icon);
            couponCodeTextView = itemView.findViewById(R.id.coupon_code_text_view);
            couponDescriptionTextView = itemView.findViewById(R.id.coupon_description_text_view);
            saveAmountTextView = itemView.findViewById(R.id.save_amount_text_view);
        }
    }
}
