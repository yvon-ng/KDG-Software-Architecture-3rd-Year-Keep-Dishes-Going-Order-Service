package be.kdg.sa.backend.infrastructure.dish;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

//@CrossOrigin(originPatterns = "http://localhost:[*]")
@Configuration
public class ExternalDishCatalogConfig {
    @Bean("dishCatalogApi")
    RestClient restaurantCatalogRestTemplate(@Value("http://localhost:8080/api/dishes") final String url) {
        return RestClient.create(url);
    }
}
