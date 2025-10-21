package be.kdg.sa.backend.api;

import be.kdg.sa.backend.application.OrderService;
import be.kdg.sa.backend.config.RabbitMQTopology;
import be.kdg.sa.backend.domain.order.Order;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
@RequestMapping("/api/orders")
//@CrossOrigin(originPatterns = "http://localhost:[*]")
public class OrderController {
    private final OrderService orderService;
    private final RabbitTemplate rabbitTemplate;


    public OrderController(OrderService orderService, RabbitTemplate rabbitTemplate) {
        this.orderService = orderService;
        this.rabbitTemplate = rabbitTemplate;
    }

    @GetMapping( {"", "/"})
    public Collection<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping
    void placeOrder() {
        Order order = new Order(1, "Chocolate Cake", 4.95,"Moist chocolate cake with dark chocolate ganache.");
        rabbitTemplate.convertAndSend(RabbitMQTopology.ORDER_PLACED_NAME,"order.placed.test" , order);
    }

}
