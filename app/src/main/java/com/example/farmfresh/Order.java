package com.example.farmfresh;

import java.io.Serializable;

public class Order implements Serializable {
    private String orderNumber;
    private String date;
    private String customerName;
    private String itemCount;
    private String total;
    private String status;

    public Order(String orderNumber, String date, String customerName, String itemCount, String total, String status) {
        this.orderNumber = orderNumber;
        this.date = date;
        this.customerName = customerName;
        this.itemCount = itemCount;
        this.total = total;
        this.status = status;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public String getDate() {
        return date;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getItemCount() {
        return itemCount;
    }

    public String getTotal() {
        return total;
    }

    public String getStatus() {
        return status;
    }
}
