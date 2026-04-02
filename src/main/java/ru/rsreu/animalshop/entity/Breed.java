package ru.rsreu.animalshop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "breeds")
@NoArgsConstructor
@Getter
public class Breed {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Setter
    private String name;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    @Setter
    private Category category;

    public Breed(String name, Category category) {
        this.name = name;
        this.category = category;
    }

    @OneToMany(mappedBy = "breed")
    private List<Animal> animals;
}
