package ru.rsreu.animalshop.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Setter
public class OrderResponse {
    private Long id;
    private LocalDateTime orderDate;
    private Integer quantity;
    private Double totalPrice;
    private String animalName;
    private String customerName;
    private String email;
}
