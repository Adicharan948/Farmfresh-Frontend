package com.example.farmfresh.model;

public class DateSlot {
    private final String day;
    private final String date;
    private final String month;
    private boolean isSelected;

    public DateSlot(String day, String date, String month, boolean isSelected) {
        this.day = day;
        this.date = date;
        this.month = month;
        this.isSelected = isSelected;
    }

    public String getDay() {
        return day;
    }

    public String getDate() {
        return date;
    }

    public String getMonth() {
        return month;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }
}
