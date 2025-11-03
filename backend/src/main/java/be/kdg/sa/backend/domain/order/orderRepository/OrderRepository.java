package be.kdg.sa.backend.domain.order.orderRepository;

import be.kdg.sa.backend.domain.order.Order;

import java.util.Collection;

public interface OrderRepository {
    Collection<Order> getAllOrders();
    Order addOrder(Order order);
}
