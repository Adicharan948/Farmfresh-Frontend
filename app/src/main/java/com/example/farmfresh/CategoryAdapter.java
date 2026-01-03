package com.example.farmfresh;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.VH> {

    private Context context;
    private List<Category> list;

    public CategoryAdapter(Context context, List<Category> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context)
                .inflate(R.layout.item_product_category, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {

        Category c = list.get(position);

        h.icon.setImageResource(c.getImage());
        h.name.setText(c.getName());
        h.count.setText(c.getCount());

        // ✅ OPEN CATEGORY-WISE PRODUCT LIST
        h.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ProductDetailsActivity.class);
            intent.putExtra("category_name", c.getName());
            intent.putExtra("category_image", c.getImage());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class VH extends RecyclerView.ViewHolder {

        ImageView icon;
        TextView name, count;

        VH(@NonNull View v) {
            super(v);
            icon = v.findViewById(R.id.category_image);
            name = v.findViewById(R.id.category_name);
            count = v.findViewById(R.id.category_count);
        }
    }
}
