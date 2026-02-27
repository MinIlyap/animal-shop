package ru.rsreu.animalshop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "animals")
@Getter
@NoArgsConstructor
public class Animal {
    @Id
    private String id;

    @Setter
    private String name;

    @Setter
    private Integer age;

    @Setter
    private double price;

    @Setter
    private String breedId;

    public Animal(String name, Integer age, double price, String breedId) {
        this.name = name;
        this.age = age;
        this.price = price;
        this.breedId = breedId;
    }
}
