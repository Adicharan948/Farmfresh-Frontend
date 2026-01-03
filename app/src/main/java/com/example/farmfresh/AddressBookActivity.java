package com.example.farmfresh;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;

import java.util.ArrayList;
import java.util.List;

public class AddressBookActivity extends AppCompatActivity {

    private RecyclerView addressRecyclerView;
    private AddressAdapter addressAdapter;
    private List<Address> addressList;
    private TextView addNewAddressText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_address_book);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        addressRecyclerView = findViewById(R.id.address_recycler_view);
        addressRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        addressList = new ArrayList<>();
        addressList.add(new Address("Home", "Priya Sharma", "123 Main Street, Andheri West, Mumbai, Maharashtra 400058", "+91 98765 43210", true));
        addressList.add(new Address("Work", "Priya Sharma", "456 Business Park, Bandra East, Mumbai, Maharashtra 400051", "+91 98765 43210", false));

        addressAdapter = new AddressAdapter(addressList);
        addressRecyclerView.setAdapter(addressAdapter);

        addNewAddressText = findViewById(R.id.add_new_address_text);
        addNewAddressText.setOnClickListener(v -> {
            startActivity(new Intent(AddressBookActivity.this, AddAddressActivity.class));
        });
    }
}
