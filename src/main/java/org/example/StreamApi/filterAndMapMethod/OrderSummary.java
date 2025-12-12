package org.example.StreamApi.filterAndMapMethod;

public class OrderSummary {
    private String customerName;
    private int itemCount;
    private Double totalCost;

    public OrderSummary(String customerName, int itemCount, Double totalCost) {
        this.customerName = customerName;
        this.itemCount = itemCount;
        this.totalCost = totalCost;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getItemCount() {
        return itemCount;
    }

    public void setItemCount(int itemCount) {
        this.itemCount = itemCount;
    }

    public Double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(Double totalCost) {
        this.totalCost = totalCost;
    }

    @Override
    public String toString() {
        return "OrderSummary{customerName='" + customerName + "', itemCount=" + itemCount + ", totalCost=" + totalCost + "}";
    }
}