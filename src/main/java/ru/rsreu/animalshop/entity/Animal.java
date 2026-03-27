package ru.rsreu.animalshop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "animals")
@NoArgsConstructor
@Getter
public class Animal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Setter
    private String name;

    @Column(nullable = false)
    @Setter
    private Integer age;

    @Column(nullable = false)
    @Setter
    private double price;

    @ManyToOne
    @JoinColumn(name = "breed_id", nullable = false)
    @Setter
    private Breed breed;

    @OneToMany(mappedBy = "animal")
    private List<Order> orders;

    public Animal(String name, Integer age, double price, Breed breed) {
        this.name = name;
        this.age = age;
        this.price = price;
        this.breed = breed;
    }
}
