package ru.rsreu.animalshop.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConfigurationProperties(prefix = "app")
@Getter
@Setter
public class AppProperties {
    private Shop shop = new Shop();
    private Notification notification = new Notification();
    private List<String> adminEmails = List.of();

    @Getter
    @Setter
    public static class Shop {
        private int maxAnimalsPerPage = 20;
        private double defaultDiscount = 0.0;
    }

    @Getter
    @Setter
    public static class Notification {
        private boolean enabled = true;
        private String emailFrom = "noreply@animalshop.ru";
    }
}
