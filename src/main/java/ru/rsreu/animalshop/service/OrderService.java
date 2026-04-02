package ru.rsreu.animalshop.service;

import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import ru.rsreu.animalshop.config.AppProperties;
import ru.rsreu.animalshop.entity.Order;
import ru.rsreu.animalshop.entity.User;
import ru.rsreu.animalshop.entity.dto.OrderForm;
import ru.rsreu.animalshop.entity.mapping.OrderMapper;
import ru.rsreu.animalshop.repository.AnimalRepository;
import ru.rsreu.animalshop.repository.OrderRepository;
import ru.rsreu.animalshop.repository.UserRepository;

@Service
@AllArgsConstructor
public class OrderService {
    private final OrderMapper orderMapper;
    private final OrderRepository orderRepo;
    private final UserRepository userRepo;
    private final AppProperties appProperties;
    private final AnimalRepository animalRepository;

    public Order processOrder(OrderForm orderForm) {
        Order processingOrder = orderMapper.fromForm(orderForm, animalRepository);

        double priceAfterDiscount = processingOrder.getAnimal().getPrice()
                * (1 - appProperties.getShop().getDefaultDiscount());
        double totalPrice = priceAfterDiscount * processingOrder.getQuantity();

        User currentUser = getCurrentUser();

        processingOrder.setUser(currentUser);
        processingOrder.setTotalPrice(totalPrice);

        orderRepo.save(processingOrder);

        if (appProperties.getNotification().isEnabled()) {
            sendOrderConfirmation(processingOrder);
        }

        return processingOrder;
    }

    public User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) {
            throw new RuntimeException("No authentication found");
        }

        Object principal = auth.getPrincipal();
        String username = null;

        if (principal instanceof UserDetails) {
            username = ((UserDetails) principal).getUsername();
        } else if (principal instanceof Jwt) {
            Jwt jwt = (Jwt) principal;
            // Попробуем извлечь username из стандартного claim "sub"
            username = jwt.getSubject();
            if (username == null) {
                // Если sub отсутствует, попробуем другой распространённый claim
                username = jwt.getClaim("user_name");
            }
            if (username == null) {
                // Если используется Client Credentials, информации о пользователе нет
                throw new RuntimeException("JWT does not contain user identifier (sub or user_name claim)");
            }
        } else {
            throw new RuntimeException("Unsupported principal type: " + principal.getClass());
        }

        // Ищем пользователя по username (или email) в базе
        String finalUsername = username;
        return userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + finalUsername));
    }

    private void sendOrderConfirmation(Order order) {
        System.out.println("Отправка письма с " + appProperties.getNotification().getEmailFrom() +
                " о заказе номер " + order.getId());
    }
}
