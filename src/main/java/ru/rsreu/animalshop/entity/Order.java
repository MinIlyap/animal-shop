package ru.rsreu.animalshop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Getter
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Setter
    private String customerName;

    @Column(nullable = false)
    @Setter
    private String email;

    @Column(nullable = false)
    @Setter
    private Integer quantity;

    @Column(nullable = false)
    @Setter
    private LocalDateTime orderDate;

    @Column(nullable = false)
    @Setter
    private double totalPrice;

    @ManyToOne
    @JoinColumn(name = "animal_id", nullable = false)
    @Setter
    private Animal animal;
}
