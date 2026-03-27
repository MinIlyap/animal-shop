package ru.rsreu.animalshop.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.server.authorization.token.JwtEncodingContext;
import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenCustomizer;

@Configuration
public class TokenCustomizerConfig {

    @Bean
    public OAuth2TokenCustomizer<JwtEncodingContext> tokenCustomizer() {
        return context -> {
            if (context.getAuthorizationGrantType().getValue().equals("client_credentials")) {
                // Для client credentials можно добавить фиксированный user_id,
                // либо извлечь его из каких-то настроек (например, из клиентской конфигурации)
                context.getClaims().claim("user_id", 1L); // замените на реальный идентификатор
                context.getClaims().claim("user_name", "system"); // опционально
            }
        };
    }
}