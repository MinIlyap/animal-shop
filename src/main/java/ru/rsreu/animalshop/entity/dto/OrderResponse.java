package ru.rsreu.animalshop.entity.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponse {
    private Long id;
    private LocalDateTime orderDate;
    private Integer quantity;
    private Double totalPrice;
    private String animalName;
    private String customerName;
    private String email;
}
