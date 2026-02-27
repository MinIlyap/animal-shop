package ru.rsreu.animalshop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "categories")
@Getter
@NoArgsConstructor
public class Category {
    @Id
    private String id;

    @Setter
    private String name;

    @Setter
    private String description;

    public Category(String name, String description) {
        this.name = name;
        this.description = description;
    }
}
