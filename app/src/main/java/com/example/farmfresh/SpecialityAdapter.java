package com.example.farmfresh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class SpecialityAdapter extends BaseAdapter {

    private Context context;
    private String[] specialities;
    private List<String> selectedSpecialities = new ArrayList<>();

    public SpecialityAdapter(Context context, String[] specialities) {
        this.context = context;
        this.specialities = specialities;
    }

    @Override
    public int getCount() {
        return specialities.length;
    }

    @Override
    public Object getItem(int position) {
        return specialities[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        TextView textView;
        if (convertView == null) {
            textView = (TextView) LayoutInflater.from(context).inflate(R.layout.speciality_item, parent, false);
        } else {
            textView = (TextView) convertView;
        }

        String speciality = specialities[position];
        textView.setText(speciality);

        textView.setOnClickListener(v -> {
            if (selectedSpecialities.contains(speciality)) {
                selectedSpecialities.remove(speciality);
                textView.setSelected(false);
            } else {
                selectedSpecialities.add(speciality);
                textView.setSelected(true);
            }
        });

        return textView;
    }

    public List<String> getSelectedSpecialities() {
        return selectedSpecialities;
    }
}
