package be.kdg.sa.backend.application.orderService;

import be.kdg.sa.backend.domain.order.Order;
import be.kdg.sa.backend.domain.order.orderRepository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class OrderService {
    private OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Collection<Order> getAllOrders() {
        return orderRepository.getAllOrders();
    }
}
