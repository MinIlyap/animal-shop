package ru.rsreu.animalshop.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class AnimalResponse {
    private Long id;
    private String name;
    private Integer age;
    private Double price;
    private String breedName;
    private String categoryName;
}
