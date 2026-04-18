package ru.rsreu.animalshop.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import ru.rsreu.animalshop.config.AppProperties;
import ru.rsreu.animalshop.entity.Animal;
import ru.rsreu.animalshop.entity.Order;
import ru.rsreu.animalshop.entity.User;
import ru.rsreu.animalshop.entity.dto.OrderForm;
import ru.rsreu.animalshop.entity.dto.OrderResponse;
import ru.rsreu.animalshop.entity.mapping.OrderMapper;
import ru.rsreu.animalshop.repository.OrderRepository;
import ru.rsreu.animalshop.repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class OrderService {
    private final OrderMapper orderMapper;
    private final OrderRepository orderRepo;
    private final UserRepository userRepo;
    private final AppProperties appProperties;
    private final AnimalService animalService;

    public Order processOrder(OrderForm orderForm) {
        Animal animal = animalService.getAnimal(orderForm.getAnimalId());

        Order processingOrder = orderMapper.fromForm(orderForm, animal);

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
            username = jwt.getSubject();
            if (username == null) {
                username = jwt.getClaim("user_name");
            }
            if (username == null) {
                throw new RuntimeException("JWT does not contain user identifier (sub or user_name claim)");
            }
        } else {
            throw new RuntimeException("Unsupported principal type: " + principal.getClass());
        }

        String finalUsername = username;
        return userRepo.findByUsername(username)
                .orElse(null);
    }

    private void sendOrderConfirmation(Order order) {
        System.out.println("Отправка письма с " + appProperties.getNotification().getEmailFrom() +
                " о заказе номер " + order.getId());
    }

    public List<Order> getOrdersForUser(User user) {
        return orderRepo.findByUserId(user.getId());
    }

    public List<OrderResponse> getAllOrderResponsesForUser(User user) {
        List<Order> orders = getOrdersForUser(user);

        return orders.stream()
                .map(orderMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public OrderResponse saveOrder(OrderForm orderForm) {
        Order order = processOrder(orderForm);

        return orderMapper.toResponse(order);
    }
}
