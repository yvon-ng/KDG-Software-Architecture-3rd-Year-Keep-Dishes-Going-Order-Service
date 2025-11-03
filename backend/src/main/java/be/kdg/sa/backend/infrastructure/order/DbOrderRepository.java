package be.kdg.sa.backend.infrastructure.order;

import be.kdg.sa.backend.domain.order.Order;
import be.kdg.sa.backend.domain.order.orderRepository.OrderRepository;
import be.kdg.sa.backend.infrastructure.order.jpa.JpaOrderEntity;
import be.kdg.sa.backend.infrastructure.order.jpa.JpaOrderRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;

@Repository
public class DbOrderRepository implements OrderRepository {
    private final JpaOrderRepository jpaOrderRepository;

    public DbOrderRepository(JpaOrderRepository jpaOrderRepository) {
        this.jpaOrderRepository = jpaOrderRepository;
    }

    @Override
    public Collection<Order> getAllOrders() {
        return jpaOrderRepository.findAll()
                .stream()
                .map(JpaOrderEntity::toDomain)
                .toList();
    }

    @Override
    public Order addOrder(Order order) {
        JpaOrderEntity jpaOrder = JpaOrderEntity.fromDomain(order);
        jpaOrderRepository.save(jpaOrder);
        return order;
    }
}
