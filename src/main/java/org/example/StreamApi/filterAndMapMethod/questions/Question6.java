package org.example.StreamApi.filterAndMapMethod.questions;

import org.example.StreamApi.filterAndMapMethod.Item;
import org.example.StreamApi.filterAndMapMethod.Order;
import org.example.StreamApi.filterAndMapMethod.OrderSummary;

import java.util.Arrays;
import java.util.List;

public class Question6 {
    public static void main(String[] args) {
        /*
            Question 6 :
            you have a list of Order objects. Each Order has an id, customerName, totalAmount,
            and a List of Item objects, where each Item has name and price.
            You have to -
                > Filter the orders where The total order amount is greater than or equal to 150
                  and the customerName contains the letter 'e'.
                > Map the remaining orders into a list of OrderSummary objects that only contain -
                  customerName (in lowercase), total number of items in that order, sum of prices of the items (total cost).
                > Sort the resulting list of OrderSummary objects by the total number of items in ascending order.
                > Collect the result into a list of OrderSummary objects.
        */

        List<Order> orders = Arrays.asList(
                new Order(1, "Alice", 200.0, Arrays.asList(new Item("Laptop", 1000.0), new Item("Mouse", 25.0), new Item("Keyboard", 50.0))),
                new Order(2, "Bob", 100.0, Arrays.asList(new Item("Phone", 600.0), new Item("Charger", 20.0))),
                new Order(3, "Charlie", 180.0, Arrays.asList(new Item("Tablet", 300.0), new Item("Headphones", 80.0))),
                new Order(4, "David", 160.0, Arrays.asList(new Item("Monitor", 150.0))),
                new Order(5, "Eve", 250.0, Arrays.asList(new Item("Camera", 400.0), new Item("Lens", 100.0))),
                new Order(6, "Anna", 300.0, Arrays.asList(new Item("Laptop", 1200.0), new Item("Mouse", 30.0), new Item("Keyboard", 60.0)))
        );

        List<OrderSummary> list = orders.stream().filter(order -> order.getTotalAmount() >= 150 && order.getCustomerName().contains("e"))
                .map(order -> new OrderSummary(order.getCustomerName().toLowerCase(),
                        order.getItems().size(),
                        order.getItems().stream().mapToDouble(Item::getPrice).sum()))
                .sorted((order1, order2) -> Integer.compare(order1.getItemCount(), order2.getItemCount()))
                .toList();

        System.out.println(list);
    }
}
