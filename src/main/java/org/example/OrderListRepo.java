package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrderListRepo implements OrderRepo {
    private List<Order> orders = new ArrayList<>();


    @Override
    public void addOrder(Order order) {
        orders.add(order);
    }

    @Override
    public void removeOrder(Order orderId) {
        orders.removeIf(order -> order.id().equals(orderId));
    }

    @Override
    public Optional<Order> getSingle(String orderId) {
        return orders.stream()
                .filter(order -> order.id().equals(orderId))
                .findFirst();
    }

    @Override
    public List<Order> getAll() {
        return new ArrayList<>(orders);
    }
}