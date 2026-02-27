package ru.rsreu.animalshop.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class AnimalView {
    private String id;
    private String name;
    private Integer age;
    private String breed;
    private String category;
    private Double price;
}
