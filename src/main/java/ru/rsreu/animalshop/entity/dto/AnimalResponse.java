package ru.rsreu.animalshop.entity.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AnimalResponse {
    private Long id;
    private String name;
    private Integer age;
    private Double price;
    private String breedName;
    private String categoryName;
}
