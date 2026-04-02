package ru.rsreu.animalshop.entity.mapping;

import org.mapstruct.*;
import ru.rsreu.animalshop.entity.Order;
import ru.rsreu.animalshop.entity.dto.OrderForm;
import ru.rsreu.animalshop.entity.dto.OrderResponse;
import ru.rsreu.animalshop.repository.AnimalRepository;

import java.time.LocalDateTime;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "animal", ignore = true)
    @Mapping(target = "orderDate", ignore = true)
    Order fromForm(OrderForm orderForm, @Context AnimalRepository repository);

    @AfterMapping
    default void enrichWithAnimalData(OrderForm orderForm,
                                     @MappingTarget Order order,
                                     @Context AnimalRepository repository) {

        order.setOrderDate(LocalDateTime.now());
        order.setAnimal(repository.findById(orderForm.getAnimalId())
                .orElseThrow(() -> new IllegalArgumentException("Такого животного не существует")));
    }

    @Mapping(target = "animalName", expression = "java(order.getAnimal().getName())")
    @Mapping(target = "customerName", expression = "java(order.getUser() != null ? order.getUser().getUsername() : new String())")
    @Mapping(target = "email", expression = "java(order.getUser() != null ? order.getUser().getEmail() : new String())")
    OrderResponse toResponse(Order order);
}
