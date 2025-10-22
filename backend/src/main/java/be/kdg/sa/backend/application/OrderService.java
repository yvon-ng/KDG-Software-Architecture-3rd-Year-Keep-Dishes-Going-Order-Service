package be.kdg.sa.backend.application;

import be.kdg.sa.backend.domain.order.*;
import be.kdg.sa.backend.domain.order.orderRepository.OrderRepository;
import org.aspectj.weaver.ast.Or;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.Collection;
import java.util.Currency;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {
    private OrderRepository dbOrderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.dbOrderRepository = orderRepository;
    }

    public Collection<Order> getAllOrders() {
        return dbOrderRepository.getAllOrders();
    }

    public Order addOrder(UUID restaurantId, String currency, BigDecimal amount, List<OrderedDish> items) {
        OrderId orderId = new OrderId(UUID.randomUUID());
        Timestamp time = Timestamp.from(Instant.now());
        Money money = new Money(Currency.getInstance(currency), amount);
        Order order = new Order(orderId, restaurantId, time, OrderStatus.PLACED, money, items);

        dbOrderRepository.addOrder(order);
        return order;
    }
}
