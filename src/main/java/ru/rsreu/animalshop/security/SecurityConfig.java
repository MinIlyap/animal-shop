package ru.rsreu.animalshop.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.oauth2.server.authorization.OAuth2AuthorizationServerConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    private final MyUserDetailsService myUserDetailsService;

    @Bean
    @Order(2)
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/api/**")
                .csrf(csrf -> csrf.ignoringRequestMatchers("/api/**"))
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/register", "/login", "/css/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/animals/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/categories/**", "/api/breeds/**").hasAuthority("SCOPE_read")
                        .requestMatchers(HttpMethod.GET, "/api/orders/**").hasAuthority("SCOPE_read")
                        .requestMatchers(HttpMethod.POST, "/api/animals/**", "/api/categories/**",
                                "/api/breeds/**").hasAllAuthorities("SCOPE_read", "SCOPE_write")
                        .requestMatchers(HttpMethod.PUT, "/api/**").hasAllAuthorities("SCOPE_read", "SCOPE_write")
                        .requestMatchers(HttpMethod.DELETE, "/api/**").hasAllAuthorities("SCOPE_read",
                                "SCOPE_write", "SCOPE_delete")
                        .requestMatchers("/admin/**").hasAllAuthorities("SCOPE_read", "SCOPE_write", "SCOPE_delete")
                        .anyRequest().hasAllAuthorities("SCOPE_read", "SCOPE_write")
                )

                .oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()));

        return http.build();
    }

    @Bean
    @Order(3)
    public SecurityFilterChain simpleFilterChain(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/**")
                .csrf(csrf -> csrf.ignoringRequestMatchers("/api/**"))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/register", "/login", "/css/**").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/admin/animals/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/admin/categories/**", "/admin/breeds/**", "/admin/orders/**").authenticated()
                        .requestMatchers(HttpMethod.POST, "/admin/categories/**", "/admin/animals/**", "/admin/breeds/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/order").authenticated()
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/profile", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")
                        .permitAll()
                )
                .userDetailsService(myUserDetailsService);
        return http.build();
    }

    @Bean
    @Order(1)
    public SecurityFilterChain authorizationServerSecurityFilterChain(HttpSecurity http) throws Exception {
        OAuth2AuthorizationServerConfigurer authorizationServerConfigurer = new OAuth2AuthorizationServerConfigurer();
        http.apply(authorizationServerConfigurer)
                .oidc(Customizer.withDefaults());

        http.securityMatcher(authorizationServerConfigurer.getEndpointsMatcher())
                .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
                .csrf(csrf -> csrf.ignoringRequestMatchers(authorizationServerConfigurer.getEndpointsMatcher()));

        return http.build();
    }
}