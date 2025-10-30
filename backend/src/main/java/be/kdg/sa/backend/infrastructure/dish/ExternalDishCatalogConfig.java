package be.kdg.sa.backend.infrastructure.dish;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ExternalDishCatalogConfig {
    @Bean("dishCatalogApi")
    RestClient restaurantCatalogRestTemplate(@Value("http://localhost:8080/api/menus") final String url) {
        return RestClient.create(url);
    }
}
