package ru.rsreu.animalshop.service;

import lombok.AllArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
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
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        return userRepo.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new IllegalStateException("User not found"));
    }

    private void sendOrderConfirmation(Order order) {
        System.out.println("Отправка письма с " + appProperties.getNotification().getEmailFrom() +
                " о заказе номер " + order.getId());
    }
}
