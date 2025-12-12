package org.example.StreamApi.filterAndMapMethod.questions;

import org.example.StreamApi.filterAndMapMethod.Item;
import org.example.StreamApi.filterAndMapMethod.Order;
import org.example.StreamApi.filterAndMapMethod.OrderSummary;

import java.util.Arrays;
import java.util.List;

public class Question5 {
    public static void main(String[] args) {
        /*
            Question 5 :
            you have a list of Order objects. Each Order has an id, customerName, totalAmount,
            and a List of Item objects, where each Item has name and price.
            You have to -
                > Filter the orders where The total order amount is greater than 100
                  and the customerName starts with a letter "A" or "B".
                > Map the remaining orders into a list of OrderSummary objects that only contain -
                  customerName (in uppercase), total number of items in that order, sum of prices of the items (total cost).
                > Sort the resulting list of OrderSummary objects by the total cost in descending order.
                > Collect the result into a list.
        */

        List<Order> orders = Arrays.asList(
                new Order(1, "Alice", 120.0, Arrays.asList(new Item("Laptop", 1000.0), new Item("Mouse", 25.0), new Item("Keyboard", 50.0))),
                new Order(2, "Bob", 90.0, Arrays.asList(new Item("Phone", 600.0), new Item("Charger", 20.0))),
                new Order(3, "Charlie", 200.0, Arrays.asList(new Item("Tablet", 300.0), new Item("Headphones", 80.0))),
                new Order(4, "David", 150.0, Arrays.asList(new Item("Monitor", 150.0))),
                new Order(5, "Bella", 250.0, Arrays.asList(new Item("Camera", 400.0), new Item("Lens", 100.0))),
                new Order(6, "Eve", 50.0, Arrays.asList(new Item("Mouse", 25.0), new Item("Keyboard", 30.0))),
                new Order(7, "Brendon", 500.0, Arrays.asList(new Item("Mouse", 250.0), new Item("Keyboard", 3000.0)))
        );

        List<OrderSummary> orderSummaryList = orders.stream().filter(order ->
                        order.getTotalAmount() > 100
                                && (order.getCustomerName().startsWith("A") || order.getCustomerName().startsWith("B")))
                .map(order
                        -> new OrderSummary(
                                order.getCustomerName().toUpperCase(),
                                order.getItems().size(),
//                                order.getItems().stream().mapToDouble(item -> item.getPrice()).sum()))
                                order.getItems().stream().mapToDouble(Item::getPrice).sum()))
                .sorted((order1, order2) -> Double.compare(order2.getTotalCost(), order1.getTotalCost()))
                .toList();

        System.out.println("Result = \n" + orderSummaryList);

//        List<Item> list = Arrays.asList(new Item("Laptop", 1000.0), new Item("Mouse", 25.0), new Item("Keyboard", 50.0));
//        double sum = list.stream().mapToDouble(item -> item.getPrice()).sum();
//        System.out.println(sum);
    }
}
