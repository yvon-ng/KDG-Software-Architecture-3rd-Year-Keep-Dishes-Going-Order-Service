package be.kdg.sa.backend.api;

import be.kdg.sa.backend.application.orderService.OrderService;
import be.kdg.sa.backend.domain.order.Order;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
@RequestMapping("/api/orders")
//@CrossOrigin(originPatterns = "http://localhost:[*]")
public class OrderRestController {
    private OrderService orderService;

    public OrderRestController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping( {"", "/"})
    public Collection<Order> getAllOrders() {
        return orderService.getAllOrders();
    }


}
