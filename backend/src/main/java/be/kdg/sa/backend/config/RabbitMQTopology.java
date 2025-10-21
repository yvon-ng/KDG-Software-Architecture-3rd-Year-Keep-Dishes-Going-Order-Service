package be.kdg.sa.backend.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;

public class RabbitMQTopology {
    public static final String ORDER_PLACED_NAME = "exchange";

    @Bean
    TopicExchange Exchange() {
        return new TopicExchange(ORDER_PLACED_NAME);
    }

}
