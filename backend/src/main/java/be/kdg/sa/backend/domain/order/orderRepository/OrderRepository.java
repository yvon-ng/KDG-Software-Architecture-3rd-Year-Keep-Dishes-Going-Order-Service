package be.kdg.sa.backend.domain.order.orderRepository;

import be.kdg.sa.backend.domain.order.Order;

import java.util.Collection;

public interface OrderRepository {
    Collection<Order> getAllOrders();
    void addOrder(Order order);
}
