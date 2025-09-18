package be.kdg.sa.backend.domain.OrderRepository;

import be.kdg.sa.backend.domain.Order.Order;

import java.util.Collection;

public interface OrderRepository {
    Collection<Order> getAllOrders();
}
