package com.example.farmfresh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AddressAdapter extends RecyclerView.Adapter<AddressAdapter.AddressViewHolder> {

    private List<Address> addressList;

    public AddressAdapter(List<Address> addressList) {
        this.addressList = addressList;
    }

    @NonNull
    @Override
    public AddressViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_address, parent, false);
        return new AddressViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AddressViewHolder holder, int position) {
        Address address = addressList.get(position);
        holder.bind(address);
    }

    @Override
    public int getItemCount() {
        return addressList.size();
    }

    class AddressViewHolder extends RecyclerView.ViewHolder {

        private TextView addressTypeText, defaultText, nameText, addressText, phoneText, setDefaultText;

        public AddressViewHolder(@NonNull View itemView) {
            super(itemView);
            addressTypeText = itemView.findViewById(R.id.address_type_text);
            defaultText = itemView.findViewById(R.id.default_text);
            nameText = itemView.findViewById(R.id.name_text);
            addressText = itemView.findViewById(R.id.address_text);
            phoneText = itemView.findViewById(R.id.phone_text);
            setDefaultText = itemView.findViewById(R.id.set_default_text);
        }

        public void bind(Address address) {
            addressTypeText.setText(address.getType());
            nameText.setText(address.getName());
            addressText.setText(address.getAddress());
            phoneText.setText(address.getPhone());

            if (address.isDefault()) {
                defaultText.setVisibility(View.VISIBLE);
                setDefaultText.setVisibility(View.GONE);
            } else {
                defaultText.setVisibility(View.GONE);
                setDefaultText.setVisibility(View.VISIBLE);
            }
        }
    }
}
