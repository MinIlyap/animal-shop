package ru.rsreu.animalshop.entity.mapping;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import ru.rsreu.animalshop.entity.Order;
import ru.rsreu.animalshop.entity.dto.OrderForm;
import ru.rsreu.animalshop.repository.AnimalRepository;

import java.time.LocalDateTime;

@Component
@AllArgsConstructor
public class OrderMapper {

    private final AnimalRepository repository;

    public Order fromDTO(OrderForm orderDTO) {
        Order order = new Order();

        order.setCustomerName(orderDTO.getCustomerName());
        order.setEmail(orderDTO.getEmail());
        order.setQuantity(orderDTO.getQuantity());
        order.setOrderDate(LocalDateTime.now());
        order.setAnimal(repository.findById(orderDTO.getAnimalId())
                .orElseThrow(() -> new IllegalArgumentException("Такого животного не существует")));

        return order;
    }
}
