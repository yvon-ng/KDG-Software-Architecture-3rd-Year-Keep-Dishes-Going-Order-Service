package be.kdg.sa.backend.api.order;

import be.kdg.sa.backend.api.basket.BasketDto;
import be.kdg.sa.backend.application.OrderService;
import be.kdg.sa.backend.config.RabbitMQTopology;
import be.kdg.sa.backend.domain.basket.Basket;
import be.kdg.sa.backend.domain.order.*;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Currency;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;
    private final RabbitTemplate rabbitTemplate;

    public OrderController(OrderService orderService, RabbitTemplate rabbitTemplate) {
        this.orderService = orderService;
        this.rabbitTemplate = rabbitTemplate;
    }

    @GetMapping()
    public Collection<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping
    ResponseEntity<OrderDto> placeOrder(@RequestBody AddOrderDto dto) {

        final Order order = orderService.addOrder(dto.customerId, dto.restaurantId, dto.currency, dto.amount, dto.orderedDishes);
        this.rabbitTemplate.convertAndSend(RabbitMQTopology.EXCHANGE_NAME, "order.placed", dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(OrderDto.fromDomain(order));
    }

    public record AddOrderDto(
            UUID restaurantId,
            UUID customerId,
            String currency,
            BigDecimal amount,
            List<OrderedDishDto> orderedDishes
    ) {
    }
}
