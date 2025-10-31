package be.kdg.sa.backend.application;

import be.kdg.sa.backend.domain.order.*;
import be.kdg.sa.backend.domain.order.orderRepository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class OrderService {
    private OrderRepository dbOrderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.dbOrderRepository = orderRepository;
    }

    public Collection<Order> getAllOrders() {
        return dbOrderRepository.getAllOrders();
    }

//    public Order addOrder(String currency, BigDecimal amount, Basket basket) {
//        OrderId orderId = new OrderId(UUID.randomUUID());
//        Timestamp time = Timestamp.from(Instant.now());
//        Money money = new Money(Currency.getInstance(currency), amount);
//        Order order = new Order(orderId, time, OrderStatus.PLACED, money, );
//
//        dbOrderRepository.addOrder(order);
//        return order;
//    }
}
