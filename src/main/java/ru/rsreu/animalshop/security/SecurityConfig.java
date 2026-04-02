package ru.rsreu.animalshop.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.ignoringRequestMatchers("/api/**"))
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/register", "/login", "/css/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/animals/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/categories/**", "/api/breeds/**").hasAuthority("SCOPE_read")
                        .requestMatchers(HttpMethod.GET, "/api/orders/**").hasAuthority("SCOPE_read")
                        .requestMatchers(HttpMethod.POST, "/api/animals/**", "/api/categories/**", "/api/breeds/**").hasAllAuthorities("SCOPE_read", "SCOPE_write")
                        .requestMatchers(HttpMethod.PUT, "/api/**").hasAllAuthorities("SCOPE_read", "SCOPE_write")
                        .requestMatchers(HttpMethod.DELETE, "/api/**").hasAllAuthorities("SCOPE_read", "SCOPE_delete")
                        .requestMatchers("/admin/**").hasAllAuthorities("SCOPE_read", "SCOPE_write", "SCOPE_delete")
                        .anyRequest().hasAllAuthorities("SCOPE_read", "SCOPE_write")
                )

                .oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()));

        return http.build();
    }
}