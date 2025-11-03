package be.kdg.sa.backend.application;

import be.kdg.sa.backend.api.order.OrderedDishDto;
import be.kdg.sa.backend.domain.basket.Basket;
import be.kdg.sa.backend.domain.basket.BasketId;
import be.kdg.sa.backend.domain.costumer.CustomerId;
import be.kdg.sa.backend.domain.order.*;
import be.kdg.sa.backend.domain.order.orderRepository.OrderRepository;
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
    private BasketService basketService;

    public OrderService(OrderRepository orderRepository, BasketService basketService) {
        this.dbOrderRepository = orderRepository;
        this.basketService = basketService;
    }

    public Collection<Order> getAllOrders() {
        return dbOrderRepository.getAllOrders();
    }

    public Order addOrder(UUID customerId, UUID restaurantId, String currency, BigDecimal amount, List<OrderedDishDto> orderedDishes) {
        OrderId orderId = new OrderId(UUID.randomUUID());
        CustomerId customerIdEntity = new CustomerId(customerId);
        Timestamp time = Timestamp.from(Instant.now());
        Money money = new Money(Currency.getInstance(currency), amount);

        Basket basket = basketService.getBasketByOrderedDishesAndCustomer(customerId, orderedDishes.stream().map(dish -> new OrderedDish(dish.dishName(), dish.quantity(), dish.currentPrice())).toList());
        Order order = new Order(orderId, restaurantId, customerIdEntity,time, OrderStatus.PLACED, money, basket);

        return dbOrderRepository.addOrder(order);
    }
}
