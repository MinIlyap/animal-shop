package ru.rsreu.animalshop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.jspecify.annotations.Nullable;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@NoArgsConstructor
@Getter
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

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
    @JoinColumn(name = "user_id", nullable = false)
    @Setter
    private User user;

    @ManyToOne
    @JoinColumn(name = "animal_id", nullable = false)
    @Setter
    private Animal animal;

    public Order(Integer quantity, LocalDateTime orderDate, Animal animal) {
        this.quantity = quantity;
        this.orderDate = orderDate;
        this.animal = animal;
    }
}
