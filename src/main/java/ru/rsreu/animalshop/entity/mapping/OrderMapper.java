package ru.rsreu.animalshop.entity.mapping;

import org.mapstruct.*;
import ru.rsreu.animalshop.entity.Animal;
import ru.rsreu.animalshop.entity.Order;
import ru.rsreu.animalshop.entity.dto.OrderForm;
import ru.rsreu.animalshop.entity.dto.OrderResponse;

import java.time.LocalDateTime;

@Mapper(componentModel = "spring", imports = LocalDateTime.class)
public interface OrderMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "orderDate", expression = "java(LocalDateTime.now())")
    Order fromForm(OrderForm orderForm, Animal animal);

    @Mapping(target = "animalName", expression = "java(order.getAnimal().getName())")
    @Mapping(target = "customerName", expression = "java(order.getUser() != null ? order.getUser().getUsername() : new String())")
    @Mapping(target = "email", expression = "java(order.getUser() != null ? order.getUser().getEmail() : new String())")
    OrderResponse toResponse(Order order);
}
