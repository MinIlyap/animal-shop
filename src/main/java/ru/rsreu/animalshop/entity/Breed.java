package ru.rsreu.animalshop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "breeds")
@NoArgsConstructor
@Getter
public class Breed {
    @Id
    private String id;

    @Setter
    private String name;

    @Setter
    private String categoryId;

    public Breed(String name, String categoryId) {
        this.name = name;
        this.categoryId = categoryId;
    }
}
