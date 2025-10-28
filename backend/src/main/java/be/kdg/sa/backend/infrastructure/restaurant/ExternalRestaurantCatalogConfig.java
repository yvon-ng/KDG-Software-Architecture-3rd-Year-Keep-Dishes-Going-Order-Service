package be.kdg.sa.backend.infrastructure.restaurant;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

//@CrossOrigin(originPatterns = "http://localhost:[*]")
@Configuration
public class ExternalRestaurantCatalogConfig {
    @Bean("restaurantCatalogApi")
    RestClient restaurantCatalogRestTemplate(@Value("http://localhost:8080/api/restaurants") final String url) {
        return RestClient.create(url);
    }
    //http://localhost:8080/api/restaurants

}
