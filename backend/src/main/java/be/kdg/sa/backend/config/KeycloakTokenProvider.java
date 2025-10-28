package be.kdg.sa.backend.config;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

@Component
public class KeycloakTokenProvider {
    @Value("${KEYCLOAK_CLIENT_ID}")
    private String clientId;
    @Value("${KEYCLOAK_CLIENT_SECRET}")
    private String clientSecret;
    @Value("${KEYCLOAK_USERNAME}")
    private String username;
    @Value("${KEYCLOAK_PASSWORD}")
    private String password;
    @Value("${KEYCLOAK_URL}")
    private String tokenUrl;

    private String cachedToken;
    private long tokenExpiryTime;

    public synchronized String getAccessToken() {
        if (cachedToken != null && System.currentTimeMillis() < tokenExpiryTime) {
            return cachedToken;
        }

        try {
//            String tokenUrl = "http://localhost:8180/realms/keepdishesgoing/protocol/openid-connect/token";

            MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
            formData.add("client_id", clientId);
            formData.add("client_secret", clientSecret);
            formData.add("username", username);
            formData.add("password", password);
            formData.add("grant_type", "password");
            formData.add("scope", "openid");

            TokenResponse response = RestClient.create()
                    .post()
                    .uri(tokenUrl)
                    .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                    .body(formData)
                    .retrieve()
                    .body(TokenResponse.class);

            if (response == null || response.accessToken == null) {
                throw new RuntimeException("Failed to get access token from Keycloak");
            }

            cachedToken = response.accessToken;
            tokenExpiryTime = System.currentTimeMillis() + (response.expiresIn - 10) * 1000; // expire 10s early
            return cachedToken;

        } catch (Exception e) {
            throw new RuntimeException("Error fetching access token", e);
        }
    }

    private static class TokenResponse {
        @JsonProperty("access_token")
        public String accessToken;
        @JsonProperty("expires_in")
        public long expiresIn;
    }
}
