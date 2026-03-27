package ru.rsreu.animalshop.entity.mapping;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import ru.rsreu.animalshop.entity.Order;
import ru.rsreu.animalshop.entity.dto.OrderForm;
import ru.rsreu.animalshop.entity.dto.OrderResponse;
import ru.rsreu.animalshop.repository.AnimalRepository;

import java.time.LocalDateTime;

@Component
@AllArgsConstructor
public class OrderMapper {
    private final AnimalRepository repository;

    public Order fromDTO(OrderForm orderDTO) {
        return new Order(
                orderDTO.getQuantity(),
                LocalDateTime.now(),
                repository.findById(orderDTO.getAnimalId())
                        .orElseThrow(() -> new IllegalArgumentException("Такого животного не существует"))
        );
    }

    public OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getOrderDate(),
                order.getQuantity(),
                order.getTotalPrice(),
                order.getAnimal().getName(),
                order.getUser().getUsername(),
                order.getUser().getEmail()
        );
    }
}
