package org.example.StreamApi.filterAndMapMethod;

import java.util.List;

public class Order {
    Integer id;
    String customerName;
    Double totalAmount;
    List<Item> items;

    public Order(Integer id, String customerName, Double totalAmount, List<Item> items) {
        this.id = id;
        this.customerName = customerName;
        this.totalAmount = totalAmount;
        this.items = items;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<Item> getItems() {
        return items;
    }
}
