package org.example;

import java.util.List;
import java.util.Optional;

public interface OrderRepo {
    void addOrder(Order order);
    void removeOrder(Order orderId);

    Optional<Order> getSingle(String orderId);
    List<Order> getAll();
}
