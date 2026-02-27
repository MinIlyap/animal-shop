package ru.rsreu.animalshop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "orders")
@NoArgsConstructor
@Getter
public class Order {
    @Id
    private String id;

    @Setter
    private String customerName;

    @Setter
    private String email;

    @Setter
    private Integer quantity;

    @Setter
    private LocalDateTime orderDate;

    @Setter
    private String animalId;
}
