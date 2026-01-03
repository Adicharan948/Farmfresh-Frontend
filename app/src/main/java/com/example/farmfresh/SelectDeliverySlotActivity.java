package com.example.farmfresh;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.farmfresh.model.DateSlot;
import com.example.farmfresh.model.TimeSlot;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class SelectDeliverySlotActivity extends AppCompatActivity {

    private DateSlotAdapter dateAdapter;
    private TimeSlotAdapter timeAdapter;
    private final List<DateSlot> dateSlots = new ArrayList<>();
    private final List<TimeSlot> timeSlots = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_delivery_slot);

        RecyclerView dateRecyclerView = findViewById(R.id.date_recycler_view);
        RecyclerView timeRecyclerView = findViewById(R.id.time_recycler_view);

        setupDateRecyclerView(dateRecyclerView);
        setupTimeRecyclerView(timeRecyclerView);

        findViewById(R.id.continue_button).setOnClickListener(v -> {
            // TODO: Navigate to the address screen
            Toast.makeText(this, "Continue to Address clicked", Toast.LENGTH_SHORT).show();
        });
    }

    private void setupDateRecyclerView(RecyclerView recyclerView) {
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        generateDateSlots();
        dateAdapter = new DateSlotAdapter(dateSlots);
        recyclerView.setAdapter(dateAdapter);
    }

    private void setupTimeRecyclerView(RecyclerView recyclerView) {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        generateTimeSlots(0); // Default to today's time slots
        timeAdapter = new TimeSlotAdapter(timeSlots);
        recyclerView.setAdapter(timeAdapter);
    }

    private void generateDateSlots() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat dayFormat = new SimpleDateFormat("EEE", Locale.getDefault());
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd", Locale.getDefault());
        SimpleDateFormat monthFormat = new SimpleDateFormat("MMM", Locale.getDefault());

        for (int i = 0; i < 4; i++) {
            String day = (i == 0) ? "Today" : (i == 1) ? "Tomorrow" : dayFormat.format(calendar.getTime());
            String date = dateFormat.format(calendar.getTime());
            String month = monthFormat.format(calendar.getTime());
            dateSlots.add(new DateSlot(day, date, month, i == 0));
            calendar.add(Calendar.DAY_OF_YEAR, 1);
        }
    }

    private void generateTimeSlots(int dayIndex) {
        timeSlots.clear();
        Calendar calendar = Calendar.getInstance();
        int currentHour = calendar.get(Calendar.HOUR_OF_DAY);

        // Define your time slots
        String[] slots = {"8:00 AM - 10:00 AM", "10:00 AM - 12:00 PM", "12:00 PM - 2:00 PM", "2:00 PM - 4:00 PM", "4:00 PM - 6:00 PM", "6:00 PM - 8:00 PM"};

        for (String slot : slots) {
            int slotStartHour = Integer.parseInt(slot.split(":")[0]);
            boolean isAvailable = (dayIndex > 0) || (currentHour < slotStartHour);
            timeSlots.add(new TimeSlot(slot, isAvailable));
        }
        if (timeAdapter != null) {
            timeAdapter.notifyDataSetChanged();
        }
    }

    // Adapters
    private class DateSlotAdapter extends RecyclerView.Adapter<DateSlotAdapter.ViewHolder> {
        private final List<DateSlot> slots;
        private int selectedPos = 0;

        DateSlotAdapter(List<DateSlot> slots) {
            this.slots = slots;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_date_slot, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            DateSlot slot = slots.get(position);
            holder.dayTextView.setText(slot.getDay());
            holder.dateTextView.setText(slot.getDate());
            holder.monthTextView.setText(slot.getMonth());

            holder.itemView.setSelected(selectedPos == position);
            holder.itemView.setOnClickListener(v -> {
                notifyItemChanged(selectedPos);
                selectedPos = holder.getAdapterPosition();
                notifyItemChanged(selectedPos);
                generateTimeSlots(selectedPos);
            });
        }

        @Override
        public int getItemCount() {
            return slots.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView dayTextView, dateTextView, monthTextView;

            ViewHolder(@NonNull View itemView) {
                super(itemView);
                dayTextView = itemView.findViewById(R.id.day_of_week_text_view);
                dateTextView = itemView.findViewById(R.id.date_text_view);
                monthTextView = itemView.findViewById(R.id.month_text_view);
            }
        }
    }

    private static class TimeSlotAdapter extends RecyclerView.Adapter<TimeSlotAdapter.ViewHolder> {
        private final List<TimeSlot> slots;

        TimeSlotAdapter(List<TimeSlot> slots) {
            this.slots = slots;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_time_slot, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            TimeSlot slot = slots.get(position);
            holder.timeSlotTextView.setText(slot.getTime());
            holder.availabilityTextView.setVisibility(slot.isAvailable() ? View.GONE : View.VISIBLE);
            holder.itemView.setEnabled(slot.isAvailable());
        }

        @Override
        public int getItemCount() {
            return slots.size();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            TextView timeSlotTextView, availabilityTextView;

            ViewHolder(@NonNull View itemView) {
                super(itemView);
                timeSlotTextView = itemView.findViewById(R.id.time_slot_text_view);
                availabilityTextView = itemView.findViewById(R.id.availability_text_view);
            }
        }
    }
}
